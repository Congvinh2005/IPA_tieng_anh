package com.example.demo;

public class SubtitleLine {
    private int index;          // số thứ tự (1,2,3,...)
    private String startTime;   // thời gian bắt đầu
    private String endTime;     // thời gian kết thúc
    private String text;
    private String pronunciation;// nội dung lời thoại

    public SubtitleLine(int index, String startTime, String endTime, String text) {
        this.index = index;
        this.startTime = startTime;
        this.endTime = endTime;
        this.text = text;
        this.pronunciation = pronunciation;
    }

    // Getter & Setter
    public int getIndex() {
        return index;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getText() {
        return text;
    }

    public void setPronunciation(String pronunciation) {
        this.pronunciation = pronunciation;
    }
    public String getPronunciation(){
        return pronunciation;
    }

    @Override
    public String toString() {
        return  index + " | " + startTime +" |  "+ endTime +" | " + text+ " | " + pronunciation;
    }
}

//package com.example.demo;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data                   // sinh getter, setter, toString, equals, hashCode
//@AllArgsConstructor     // sinh constructor đầy đủ
//@NoArgsConstructor      // sinh constructor rỗng
//public class SubtitleLine {
//    private int index;          // số thứ tự
//    private String startTime;   // thời gian bắt đầu
//    private String endTime;     // thời gian kết thúc
//    private String text;
//    private String pronunciation;// nội dung
//
//    public SubtitleLine(int index, String startTime, String endTime, String text,String pronunciation) {
//        this.index = index;
//        this.startTime = startTime;
//        this.endTime = endTime;
//        this.text = text;
//        this.pronunciation = pronunciation;
//    }
//
//    @Override
//    public String toString() {
//        return  index + " | " + startTime +" |  "+ endTime +" | " + text +" " + pronunciation;
//    }
//}

