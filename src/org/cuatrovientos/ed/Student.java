package org.cuatrovientos.ed;

public class Student {
	private String name;
	private boolean hasGoodAttitude;

	public Student(String name, boolean hasGoodAttitude) {
		this.name = name;
		this.hasGoodAttitude = hasGoodAttitude;
	}

	public float calculateAverage(float homework, float exam) {
		float mark = (homework + exam) / 2;
		if (hasGoodAttitude) {
			return mark + 1;
		} else {
			return mark;
		}
	}
	
    public float evaluateTerm(float homeworkMark, float examMark, float attitude) 
    {
		if (examMark < 5) {
			examMark = 1;
		}
		if (homeworkMark < 4) {
			homeworkMark = 1;
		}
		return (homeworkMark + examMark) / 2 + attitude;
	}

}
