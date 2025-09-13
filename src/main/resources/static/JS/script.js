console.log("script working..")

    let currtheme="light"

    changeTheme()

    function changeTheme(){

        document.querySelector('html').classList.add(currtheme);

    const changer=document.querySelector("#theme-change")
    changer.querySelector("span").textContent=currtheme==="light"?"Dark":"Light"
    changer.addEventListener("click",(event)=>{
        document.querySelector('html').classList.remove(currtheme)
    if(currtheme==="light")
    {
        currtheme="dark"
        document.querySelector('html').classList.add(currtheme)
    } 
    else{
        currtheme="light"
        document.querySelector('html').classList.add(currtheme)
        
    }
         changer.querySelector("span").textContent=currtheme=="light"?"Dark":"Light"
        
    })
}