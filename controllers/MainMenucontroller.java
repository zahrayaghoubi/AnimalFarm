package controllers;

import enums.Menu;
import enums.Role;
import enums.Type;
import models.Animal;
import models.Farm;
import models.Result;

public class MainMenucontroller {

    private boolean isAnimalNameValid(String name){
        return name.matches("[a-zA-Z]{3,}");
    }

    public Result addAnimal(String name, String type , String role){
        if(!isAnimalNameValid(name.trim()))return new Result(false,"Invalid name format.",false) ;
        Type animalType = null;
        switch (type.trim()){
            case "dog": animalType=Type.DOG ; break;
            case "pig": animalType=Type.PIG; break;
            case"cow": animalType=Type.COW ; break;
            case "sheep": animalType=Type.SHEEP ; break;
            case "horse": animalType=Type.HORSE ; break;
            default: return new Result(false,"Invalid animal type.", false);
        }
        Role myAnimalRole =null;
        boolean isSheriffOrGovernorExist = false;
        switch (role.trim()){
            case "worker": myAnimalRole =Role.WORKER;break;
            case "propaganda": myAnimalRole =Role.PROPAGANDA ; break;
            case "governor":isSheriffOrGovernorExist=true ;break;
            case "sheriff": isSheriffOrGovernorExist=true; break;
            default: return new Result(false,"Invalid role.",false) ;

        }
        if(isSheriffOrGovernorExist) return new Result(false,"There is no governor or sheriff yet!",false);

        Animal myAnimal = new Animal(animalType,name.trim(),myAnimalRole,Farm.lastIdAdded++) ;
        Farm.animals.add(myAnimal) ;

        return new Result(
                true,
                String.format(
                        "Animal added: ID=%d, Name=%s, Type=%s, Role=%s",
                        myAnimal.getId(),
                        myAnimal.getName(),
                        animalType.getNameOfType(),
                        myAnimalRole.getName()
                ) , false
        );    }

    public Result startGame(){
        if(Farm.animals.size()<4) return new Result(false,String.format("Not enough animals to start the game. Current players: %d. Add more animals.",Farm.animals.size()),false) ;

        Farm.menu = Menu.GAME ;
        Farm.makeRules();

        return new Result(true,"Bazi Shoro shod.",false);
    }

    public void exit(){
        System.exit(0);
    }

}
