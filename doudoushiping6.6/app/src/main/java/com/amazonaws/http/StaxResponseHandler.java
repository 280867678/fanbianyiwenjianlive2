package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.transform.VoidStaxUnmarshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes2.dex */
public class StaxResponseHandler<T> implements HttpResponseHandler<AmazonWebServiceResponse<T>> {

    /* renamed from: b */
    private static final Log f6322b = LogFactory.m65836a("com.amazonaws.request");

    /* renamed from: c */
    private static final XmlPullParserFactory f6323c;

    /* renamed from: a */
    private Unmarshaller<T, StaxUnmarshallerContext> f6324a;

    /* renamed from: a */
    protected void m65937a(StaxUnmarshallerContext staxUnmarshallerContext) {
    }

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return false;
    }

    static {
        try {
            f6323c = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new AmazonClientException("Couldn't initialize XmlPullParserFactory", e);
        }
    }

    public StaxResponseHandler(Unmarshaller<T, StaxUnmarshallerContext> unmarshaller) {
        this.f6324a = unmarshaller;
        if (this.f6324a == null) {
            this.f6324a = new VoidStaxUnmarshaller();
        }
    }

    /* renamed from: a */
    public AmazonWebServiceResponse<T> mo62299b(HttpResponse httpResponse) throws Exception {
        f6322b.mo65853a("Parsing service response XML");
        InputStream b = httpResponse.m65962b();
        if (b == null) {
            b = new ByteArrayInputStream("<eof/>".getBytes(StringUtils.f9201a));
        }
        XmlPullParser newPullParser = f6323c.newPullParser();
        newPullParser.setInput(b, null);
        AmazonWebServiceResponse<T> amazonWebServiceResponse = new AmazonWebServiceResponse<>();
        StaxUnmarshallerContext staxUnmarshallerContext = new StaxUnmarshallerContext(newPullParser, httpResponse.m65963a());
        staxUnmarshallerContext.m62027a("ResponseMetadata/RequestId", 2, ResponseMetadata.f5930a);
        staxUnmarshallerContext.m62027a("requestId", 2, ResponseMetadata.f5930a);
        m65937a(staxUnmarshallerContext);
        amazonWebServiceResponse.m66402a((AmazonWebServiceResponse<T>) this.f6324a.mo62018a(staxUnmarshallerContext));
        Map<String, String> e = staxUnmarshallerContext.m62022e();
        Map<String, String> a = httpResponse.m65963a();
        if (!(a == null || a.get("x-amzn-RequestId") == null)) {
            e.put(ResponseMetadata.f5930a, a.get("x-amzn-RequestId"));
        }
        amazonWebServiceResponse.m66403a(new ResponseMetadata(e));
        f6322b.mo65853a("Done parsing service response");
        return amazonWebServiceResponse;
    }
}
