package Ejercicio67;

public class Equipo {
    String teamName;
    String university;
    String programmingLanguage;
    Desarrollador[] developers;
    int teamSize ;

    Equipo(String teamName, String university, String programmingLanguage){
        this.teamName = teamName;
        this.university = university;
        this.programmingLanguage = programmingLanguage;
        teamSize = 0;
        developers = new Desarrollador[3];
    }

    boolean isFull(){
        return  developers.length == teamSize;
    }

    void addDeveloper(Desarrollador developer) throws Exception {
        if(isFull()){
            throw new Exception("El equipo está completo (max 3 desarrolladores)");
        }
        developers[teamSize] = developer;
        teamSize++;
    }

    static void validateField(String field) throws Exception{
        for(int i = 0 ; i < field.length(); i++){
            char c = field.charAt(i);
            if(Character.isDigit(c)){
                throw new Exception("El nombre no debe contener dígitos");
            }
        }
    }
}
