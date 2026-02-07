import java.lang.reflect.Array;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Course> courseArrayList=new ArrayList<Course>();
        VideoCourse videoCourse= new VideoCourse();
        InteractiveTest interactiveTest= new InteractiveTest();
        VideoCourse videoCourse1=new VideoCourse();
        courseArrayList.add(videoCourse);
        courseArrayList.add(interactiveTest);
        courseArrayList.add(interactiveTest);
        for (Course course: courseArrayList) {
            course.start();


        }
    }
}