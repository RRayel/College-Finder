package com.example.collegefinder;

import java.util.ArrayList;
public class Student
{
    private String name;
    private double GPA;
    private int SAT;
    private ArrayList<College> collegeList;

    public Student(String n, double g, int s)
    {
        name = n;
        if(g>= 0.0 && g<=5.0)
        {
            GPA =g;
        }else{GPA = 2.5;}
        if(s>=100 && s<=1600)
        {
            SAT = s;
        }else{SAT = 800;}


    }//constructor

    public double getGPA()
    {
        return GPA;
    }

    public String getName()
    {
        return name;
    }
    public int getSAT()
    {
        return SAT;
    }


    public ArrayList<College> rightCollege(ArrayList<College> collegeParam)
    {
        for(int i= 0; i<collegeParam.size(); i++)
        {
            College tempCol = collegeParam.get(i);
            if(this.getGPA() >= tempCol.getMinGpa() && this.getSAT()>=tempCol.getMinSat())
            {
                collegeList.add(tempCol);
            }
        }
        return collegeList ;
    }

    public String toString()
    {
        return name + " has a GPA of: "+ GPA + "\n A SAT score of: "+ SAT + "\n";
    }

}//class
