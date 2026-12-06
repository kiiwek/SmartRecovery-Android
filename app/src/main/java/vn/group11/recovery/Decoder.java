package vn.group11.recovery;
import java.nio.charset.StandardCharsets;
public final class Decoder {
 public static String[] decode(byte[] b) {
  if(b==null)return null;
  String[] p=new String(b,StandardCharsets.US_ASCII).trim().split("\\s*\\|\\s*",-1);
  if(p.length!=3 || !p[0].matches("---|[0-9]{3}") || !p[1].matches("---|[0-9]{3}") || !p[2].matches("--\\.--|[0-9]{1,5}\\.[0-9]{2}"))return null;
  return new String[]{p[0].equals("---")?"--":Integer.toString(Integer.parseInt(p[0])),p[1].equals("---")?"--":Integer.toString(Integer.parseInt(p[1])),p[2].equals("--.--")?"--":p[2]};
 }
}
