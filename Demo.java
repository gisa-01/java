class Human
{
  private String name;
  private int age;

  public Human(){
    age = 12;
    name = "John";
  }
  public Human(int age, String name){
    this.age = age;
    this.name = name;
  }

  public int setAge (){
    return age;
  }
  public void getAge(int age){
    this.age = age;
  }
  public String setName(){
    return name;
  }
  public void getName( String name ){
    this.name = name;
  }
}
class Demo {
  public static void main (String args[]){
    Human obj = new Human();
    Human obj1 = new Human(12, "Valentin");
    // obj.getAge(20);
    // obj.getName("Gisa");

    System.out.println(obj.setName()+ " : " + obj.setAge());
    System.out.println(obj1.setName()+ " : " + obj1.setAge());
  
  }
}