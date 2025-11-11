package edu.supmti.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
  public static void main(String[] args) throws IOException {
    Configuration conf = new Configuration();
    // conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");
    FileSystem fs = FileSystem.get(conf);

    Path filePath = new Path("/user/root/purchases.txt");
    FSDataInputStream inStream = fs.open(filePath);
    BufferedReader br = new BufferedReader(new InputStreamReader(inStream));

    String line;
    while ((line = br.readLine()) != null) {
      System.out.println(line);
    }

    br.close();
    inStream.close();
    fs.close();
  }
}
