package net.minidev.json.parser;

import com.RNFetchBlob.RNFetchBlobConst;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import net.minidev.json.writer.JsonReaderI;

/* access modifiers changed from: package-private */
public class JSONParserInputStream extends JSONParserReader {
    public JSONParserInputStream(int i) {
        super(i);
    }

    public Object parse(InputStream inputStream) throws ParseException, UnsupportedEncodingException {
        return super.parse(new InputStreamReader(inputStream, RNFetchBlobConst.RNFB_RESPONSE_UTF8));
    }

    public <T> T parse(InputStream inputStream, JsonReaderI<T> jsonReaderI) throws ParseException, UnsupportedEncodingException {
        return (T) super.parse(new InputStreamReader(inputStream, RNFetchBlobConst.RNFB_RESPONSE_UTF8), jsonReaderI);
    }
}
