package d.e.d.d1;

import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.s;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: PayResult.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f8308a;

    /* renamed from: b  reason: collision with root package name */
    private String f8309b;

    /* renamed from: c  reason: collision with root package name */
    private String f8310c;

    /* renamed from: d  reason: collision with root package name */
    private JSONObject f8311d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayResult.java */
    /* renamed from: d.e.d.d1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0217a implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f8312a;

        C0217a(d dVar) {
            this.f8312a = dVar;
        }

        public void a(JSONObject jSONObject) {
            if (s.a(jSONObject, "RetCode", 0) != 200) {
                n0.c(k0.b((int) R.string.affirm_fail));
            } else if (TextUtils.equals(a.this.f8308a, "9000")) {
                d dVar = this.f8312a;
                if (dVar != null) {
                    dVar.b();
                }
            } else if (TextUtils.equals(a.this.f8308a, "8000")) {
                n0.c(k0.b((int) R.string.pay_result_affirm));
            } else {
                n0.c(k0.b((int) R.string.pay_fail));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayResult.java */
    /* loaded from: classes.dex */
    public class b implements d.b {
        b() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            n0.c(k0.b((int) R.string.affirm_fail));
        }
    }

    /* compiled from: PayResult.java */
    /* loaded from: classes.dex */
    public enum c {
        NULL,
        OK,
        WAITING,
        FAILED
    }

    /* compiled from: PayResult.java */
    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();
    }

    public a(String str) {
        String[] split;
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(";")) {
                if (str2.startsWith("resultStatus=")) {
                    this.f8308a = a(str2, "resultStatus");
                }
                if (str2.startsWith("result=")) {
                    this.f8309b = a(str2, LoginConstants.RESULT);
                }
                if (str2.startsWith("memo=")) {
                    this.f8310c = a(str2, "memo");
                }
            }
            a(this.f8309b);
        }
    }

    public String b() {
        return this.f8309b;
    }

    public String c() {
        return this.f8308a;
    }

    public String toString() {
        return "resultStatus={" + this.f8308a + "};memo={" + this.f8310c + "};result={" + this.f8309b + "}";
    }

    private void a(String str) {
        String[] split;
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = new HashMap();
            for (String str2 : str.split(LoginConstants.AND)) {
                int indexOf = str2.indexOf(61);
                if (indexOf != -1) {
                    String substring = str2.substring(0, indexOf);
                    String substring2 = str2.substring(indexOf + 1);
                    int length = substring2.length();
                    boolean startsWith = substring2.startsWith("\"");
                    if (substring2.endsWith("\"")) {
                        length--;
                    }
                    if (startsWith || length != substring2.length()) {
                        substring2 = substring2.substring(startsWith ? 1 : 0, length);
                    }
                    if ("sign".equals(substring)) {
                        try {
                            substring2 = URLEncoder.encode(substring2, "UTF-8");
                        } catch (UnsupportedEncodingException e2) {
                            e2.printStackTrace();
                        }
                    }
                    hashMap.put(substring, substring2);
                }
            }
            if (hashMap.size() > 0) {
                try {
                    this.f8311d = new JSONObject(hashMap);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void a(d dVar) {
        JSONObject jSONObject = this.f8311d;
        if (jSONObject != null) {
            k.b().b(d.e.b.c.d(jSONObject.toString()), new C0217a(dVar), new b());
        }
    }

    private String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    public String a() {
        return this.f8310c;
    }
}
