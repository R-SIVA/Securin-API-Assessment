import {useState, useEffect} from "react";
import axios from "axios";

const TableRecipe=()=>{

    const [recipes,setRecipes]=useState([]);
    const [total,setTotal]=useState(0);
    const [page,setPage]=useState(1);
    const fetchRecipies=async(page)=>{
        const response = await axios.get(`http://localhost:8080/api/recipes?page=${page}`);
        setRecipes(response.data.data);
        setTotal(response.data.total);
        console.log(recipes)
    }
    
    return(
        <div>
            <button onClick={()=>fetchRecipies(page)}>load data</button>
        <table>
                <thead>
                    <tr>
                        <th>Title</th>
                        <th>Cusine</th>
                        <th>Rating</th>
                        <th>Total Time</th>
                        <th>No. of People serves</th>
                        <th>View Details</th>
                    </tr>
                </thead>
                <tbody>
                    {recipes.map((recipe)=>(
                        <tr key={recipe.id}>
                            <td>{recipe.title}</td>
                            <td>{recipe.cuisine}</td>
                            <td>{recipe.rating}</td>
                            <td>{recipe.total_time}</td>
                            <td>{recipe.serves}</td>
                            {/* <td>{detailsToggle?<button onClick={()=>toggleDetails(recipe)}>Hide</button>:<button onClick={()=>toggleDetails(recipe)}>Show</button>}</td> */}
                        </tr>
                    ))}
                </tbody>
            </table>

        <button onClick={()=>setPage(page-1)}>previous</button>
        <button onClick={()=>setPage(page+1)}>next</button>
</div>
    )
}

export default TableRecipe;