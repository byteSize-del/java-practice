class man{
    void wakeup(){
        System.out.println("Subject Wakedup...!");
    }

    void breakfast(){
        System.out.println("Subject does Breakfast...!");
    }

    void work(){
        System.out.println("Subject Goes to work...!");
    }

    void dinner(){
        System.out.println("Subject does Dinner...!");
    }
}

class house extends man{
    void home(){
        System.out.println("Subject Sleeps...!");
    }
}


public class Human{
    public static void main(String[] args) {
        house Sahil = new house();

        Sahil.wakeup();
        Sahil.breakfast();
        Sahil.work();
        Sahil.dinner();
        Sahil.home();
    }
}