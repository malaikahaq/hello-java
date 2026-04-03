public class Person {
    private String name;
    private int age;
    private int height;

    public Person(String name){
        this.name = name;
        this.age = 0;
        this.height = 0;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public void growOlder(){
        this.age = this.age + 25;
    }
    public void setHeight(int newHeight){
        this.height = newHeight;
    }
    public String isAttractive() {
        if (this.height > 6) {
            System.out.println("ATTRACTIVE");
        }
        return "";
    }
    @Override
    public String toString(){
        return this.name + ", age: " + this.age + " years";
        }
    }