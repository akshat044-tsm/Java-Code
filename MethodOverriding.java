class Human {
    public void intro() { System.out.println("I am a human"); }
}

class Male extends Human {
    @Override
    public void intro() { System.out.println("I am a Male"); }
}
class Female extends Human {
    @Override
    public void intro(){
        System.out.println("I am a female");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Human obj = new Male();
        obj.intro();
    }
}
