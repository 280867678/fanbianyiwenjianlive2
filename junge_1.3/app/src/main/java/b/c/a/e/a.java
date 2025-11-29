package b.c.a.e;

import android.util.Base64;
import com.junge.algorithmAide.bean.CipherData;
import com.junge.algorithmAide.db.CipherDataDao;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class a {
    public static CipherDataDao i;

    /* renamed from: a  reason: collision with root package name */
    public String f2621a;

    /* renamed from: c  reason: collision with root package name */
    public String f2623c;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f2625e;

    /* renamed from: f  reason: collision with root package name */
    public String f2626f;

    /* renamed from: g  reason: collision with root package name */
    public int f2627g;
    public byte[] h;

    /* renamed from: b  reason: collision with root package name */
    public ByteArrayOutputStream f2622b = new ByteArrayOutputStream();

    /* renamed from: d  reason: collision with root package name */
    public ByteArrayOutputStream f2624d = new ByteArrayOutputStream();

    public void a() {
        if (i != null) {
            String encodeToString = Base64.encodeToString(this.f2622b.toByteArray(), 0);
            String encodeToString2 = Base64.encodeToString(this.f2625e, 0);
            String encodeToString3 = Base64.encodeToString(this.h, 0);
            String encodeToString4 = Base64.encodeToString(this.f2624d.toByteArray(), 0);
            CipherData cipherData = new CipherData(this.f2621a);
            cipherData.setType(this.f2627g);
            cipherData.setCallStack(this.f2623c);
            cipherData.setIvBase64(encodeToString3);
            cipherData.setParamBase64(encodeToString4);
            cipherData.setResultsBase64(encodeToString);
            cipherData.setKeyBase64(encodeToString2);
            cipherData.setKeyType(this.f2626f);
            i.insert(cipherData);
        }
    }
}
