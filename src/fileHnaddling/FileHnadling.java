package fileHnaddling;

import java.io.File;
import java.io.FileOutputStream;

public class FileHnadling {
	public static void m1()
	{
		String rootpath="screenshot/fail";
		String[] str= {"abc","xyz","kjdfkdljg"};
		 File file=new File(rootpath);
		 System.out.println("file abso;ute path :"+file.getAbsolutePath());
	       try {
	    	   boolean val=file.mkdirs();
	    	   if(val) {
	    	   System.out.println("file is created");
	    	   System.out.println(file);
	    	   File f=new File(rootpath+File.separator+"test.txt");
	    	   f.createNewFile();
	    	   if(f.exists())
	    	   {
	    		   FileOutputStream fout=new FileOutputStream(f);
	    		  for(String s:str)
	    		  {
	    			  byte[] b=s.getBytes();
	    			  fout.write(b);
	    		  }
	    		   
	    	   }
	    	   
	    	   }else
	    	   {
	    		   System.out.println("file is already exists aor not created");
	    		   file.delete();
	    	   }
	       }catch(Exception e)
	       {
	    	   e.printStackTrace();
	       }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		m1();
	}

}
