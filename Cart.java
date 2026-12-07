package udemy_clone;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cart {
   private Connectivity connectivity;
   private List<Course> courses;

   public Cart() {
      this.courses = new ArrayList();
   }

   public Cart(Connectivity connectivity) {
      this.connectivity = connectivity;
      this.courses = new ArrayList();
   }

   public void addCourse(Course course) {
      this.courses.add(course);
      this.connectivity.addCourseToDatabase(course.getCourseName(), course.getDescription(), course.getPrice());
   }

   public void viewCart() {
      if (this.courses.isEmpty()) {
         System.out.println("\n.....Your cart is empty.......\r\n");
      } else {
         System.out.println("Your Cart:");
         Iterator var2 = this.courses.iterator();

         while(var2.hasNext()) {
            Course course = (Course)var2.next();
            System.out.println(course);
         }
      }

   }

   public double getTotalPrice() {
      double total = 0.0D;

      Course course;
      for(Iterator var4 = this.courses.iterator(); var4.hasNext(); total += course.getPrice()) {
         course = (Course)var4.next();
      }

      return total;
   }
}
