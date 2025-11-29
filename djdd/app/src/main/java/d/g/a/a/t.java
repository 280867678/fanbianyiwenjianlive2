package d.g.a.a;

import android.util.Log;
import com.ali.auth.third.login.LoginConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpEntity;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* compiled from: RequestParams.java */
/* loaded from: classes.dex */
public class t {
    public static final String APPLICATION_OCTET_STREAM = "application/octet-stream";

    /* renamed from: i  reason: collision with root package name */
    protected static final String f9491i = "RequestParams";

    /* renamed from: a  reason: collision with root package name */
    protected boolean f9492a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f9493b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f9494c;

    /* renamed from: d  reason: collision with root package name */
    protected final ConcurrentHashMap<String, String> f9495d;

    /* renamed from: e  reason: collision with root package name */
    protected final ConcurrentHashMap<String, c> f9496e;

    /* renamed from: f  reason: collision with root package name */
    protected final ConcurrentHashMap<String, b> f9497f;

    /* renamed from: g  reason: collision with root package name */
    protected final ConcurrentHashMap<String, Object> f9498g;

    /* renamed from: h  reason: collision with root package name */
    protected String f9499h;

    /* compiled from: RequestParams.java */
    /* loaded from: classes.dex */
    class a extends HashMap<String, String> {

        /* renamed from: c  reason: collision with root package name */
        private static final long f9500c = 1;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9501a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9502b;

        a(String str, String str2) {
            this.f9501a = str;
            this.f9502b = str2;
            put(this.f9501a, this.f9502b);
        }
    }

    /* compiled from: RequestParams.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final File f9503a;

        /* renamed from: b  reason: collision with root package name */
        public final String f9504b;

        public b(File file, String str) {
            this.f9503a = file;
            this.f9504b = str;
        }
    }

    /* compiled from: RequestParams.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final InputStream f9505a;

        /* renamed from: b  reason: collision with root package name */
        public final String f9506b;

        /* renamed from: c  reason: collision with root package name */
        public final String f9507c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f9508d;

        public c(InputStream inputStream, String str, String str2, boolean z) {
            this.f9505a = inputStream;
            this.f9506b = str;
            this.f9507c = str2;
            this.f9508d = z;
        }

        static c a(InputStream inputStream, String str, String str2, boolean z) {
            if (str2 == null) {
                str2 = t.APPLICATION_OCTET_STREAM;
            }
            return new c(inputStream, str, str2, z);
        }
    }

    public t() {
        this((Map<String, String>) null);
    }

    public void a(String str, File file) throws FileNotFoundException {
        a(str, file, (String) null);
    }

    public void b(String str, String str2) {
        if (str != null && str2 != null) {
            this.f9495d.put(str, str2);
        }
    }

    public void c(String str) {
        if (str != null) {
            this.f9499h = str;
        } else {
            Log.d(f9491i, "setContentEncoding called with null attribute");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f9495d.entrySet()) {
            if (sb.length() > 0) {
                sb.append(LoginConstants.AND);
            }
            sb.append(entry.getKey());
            sb.append(LoginConstants.EQUAL);
            sb.append(entry.getValue());
        }
        for (Map.Entry<String, c> entry2 : this.f9496e.entrySet()) {
            if (sb.length() > 0) {
                sb.append(LoginConstants.AND);
            }
            sb.append(entry2.getKey());
            sb.append(LoginConstants.EQUAL);
            sb.append("STREAM");
        }
        for (Map.Entry<String, b> entry3 : this.f9497f.entrySet()) {
            if (sb.length() > 0) {
                sb.append(LoginConstants.AND);
            }
            sb.append(entry3.getKey());
            sb.append(LoginConstants.EQUAL);
            sb.append("FILE");
        }
        for (BasicNameValuePair basicNameValuePair : b((String) null, this.f9498g)) {
            if (sb.length() > 0) {
                sb.append(LoginConstants.AND);
            }
            sb.append(basicNameValuePair.getName());
            sb.append(LoginConstants.EQUAL);
            sb.append(basicNameValuePair.getValue());
        }
        return sb.toString();
    }

    public t(Map<String, String> map) {
        this.f9495d = new ConcurrentHashMap<>();
        this.f9496e = new ConcurrentHashMap<>();
        this.f9497f = new ConcurrentHashMap<>();
        this.f9498g = new ConcurrentHashMap<>();
        this.f9499h = "UTF-8";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
        }
    }

    public void a(String str, File file, String str2) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new FileNotFoundException();
        } else if (str != null) {
            this.f9497f.put(str, new b(file, str2));
        }
    }

    public void b(String str) {
        this.f9495d.remove(str);
        this.f9496e.remove(str);
        this.f9497f.remove(str);
        this.f9498g.remove(str);
    }

    public void c(boolean z) {
        this.f9493b = z;
    }

    private HttpEntity c() {
        try {
            return new UrlEncodedFormEntity(b(), this.f9499h);
        } catch (UnsupportedEncodingException e2) {
            Log.e(f9491i, "createFormEntity failed", e2);
            return null;
        }
    }

    public void a(String str, InputStream inputStream) {
        a(str, inputStream, (String) null);
    }

    private HttpEntity c(u uVar) throws IOException {
        y yVar = new y(uVar);
        yVar.a(this.f9492a);
        for (Map.Entry<String, String> entry : this.f9495d.entrySet()) {
            yVar.b(entry.getKey(), entry.getValue(), this.f9499h);
        }
        for (BasicNameValuePair basicNameValuePair : b((String) null, this.f9498g)) {
            yVar.b(basicNameValuePair.getName(), basicNameValuePair.getValue(), this.f9499h);
        }
        for (Map.Entry<String, c> entry2 : this.f9496e.entrySet()) {
            c value = entry2.getValue();
            if (value.f9505a != null) {
                yVar.a(entry2.getKey(), value.f9506b, value.f9505a, value.f9507c);
            }
        }
        for (Map.Entry<String, b> entry3 : this.f9497f.entrySet()) {
            b value2 = entry3.getValue();
            yVar.a(entry3.getKey(), value2.f9503a, value2.f9504b);
        }
        return yVar;
    }

    public void a(String str, InputStream inputStream, String str2) {
        a(str, inputStream, str2, null);
    }

    public void b(boolean z) {
        this.f9492a = z;
    }

    private HttpEntity b(u uVar) throws IOException {
        m mVar = new m(uVar, !this.f9497f.isEmpty() || !this.f9496e.isEmpty());
        for (Map.Entry<String, String> entry : this.f9495d.entrySet()) {
            mVar.a(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, Object> entry2 : this.f9498g.entrySet()) {
            mVar.a(entry2.getKey(), entry2.getValue());
        }
        for (Map.Entry<String, b> entry3 : this.f9497f.entrySet()) {
            mVar.a(entry3.getKey(), entry3.getValue());
        }
        for (Map.Entry<String, c> entry4 : this.f9496e.entrySet()) {
            c value = entry4.getValue();
            if (value.f9505a != null) {
                mVar.a(entry4.getKey(), c.a(value.f9505a, value.f9506b, value.f9507c, value.f9508d));
            }
        }
        return mVar;
    }

    public void a(String str, InputStream inputStream, String str2, String str3) {
        a(str, inputStream, str2, str3, this.f9494c);
    }

    public void a(String str, InputStream inputStream, String str2, String str3, boolean z) {
        if (str != null && inputStream != null) {
            this.f9496e.put(str, c.a(inputStream, str2, str3, z));
        }
    }

    public void a(String str, Object obj) {
        if (str != null && obj != null) {
            this.f9498g.put(str, obj);
        }
    }

    public t(String str, String str2) {
        this(new a(str, str2));
    }

    public void a(String str, int i2) {
        if (str != null) {
            this.f9495d.put(str, String.valueOf(i2));
        }
    }

    public t(Object... objArr) {
        this.f9495d = new ConcurrentHashMap<>();
        this.f9496e = new ConcurrentHashMap<>();
        this.f9497f = new ConcurrentHashMap<>();
        this.f9498g = new ConcurrentHashMap<>();
        this.f9499h = "UTF-8";
        int length = objArr.length;
        if (length % 2 == 0) {
            for (int i2 = 0; i2 < length; i2 += 2) {
                b(String.valueOf(objArr[i2]), String.valueOf(objArr[i2 + 1]));
            }
            return;
        }
        throw new IllegalArgumentException("Supplied arguments must be even");
    }

    public void a(String str, long j2) {
        if (str != null) {
            this.f9495d.put(str, String.valueOf(j2));
        }
    }

    public void a(String str, String str2) {
        if (str != null && str2 != null) {
            Object obj = this.f9498g.get(str);
            if (obj == null) {
                obj = new HashSet();
                a(str, obj);
            }
            if (obj instanceof List) {
                ((List) obj).add(str2);
            } else if (obj instanceof Set) {
                ((Set) obj).add(str2);
            }
        }
    }

    public boolean a(String str) {
        return (this.f9495d.get(str) == null && this.f9496e.get(str) == null && this.f9497f.get(str) == null && this.f9498g.get(str) == null) ? false : true;
    }

    protected List<BasicNameValuePair> b() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, String> entry : this.f9495d.entrySet()) {
            linkedList.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        linkedList.addAll(b((String) null, this.f9498g));
        return linkedList;
    }

    public void a(boolean z) {
        this.f9494c = z;
    }

    public HttpEntity a(u uVar) throws IOException {
        if (this.f9493b) {
            return b(uVar);
        }
        if (!this.f9496e.isEmpty() || !this.f9497f.isEmpty()) {
            return c(uVar);
        }
        return c();
    }

    private List<BasicNameValuePair> b(String str, Object obj) {
        Object obj2;
        LinkedList linkedList = new LinkedList();
        if (obj instanceof Map) {
            Map map = (Map) obj;
            ArrayList arrayList = new ArrayList(map.keySet());
            if (arrayList.size() > 0 && (arrayList.get(0) instanceof Comparable)) {
                Collections.sort(arrayList);
            }
            for (Object obj3 : arrayList) {
                if ((obj3 instanceof String) && (obj2 = map.get(obj3)) != null) {
                    linkedList.addAll(b(str == null ? (String) obj3 : String.format("%s[%s]", str, obj3), obj2));
                }
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                linkedList.addAll(b(String.format("%s[%d]", str, Integer.valueOf(i2)), list.get(i2)));
            }
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                linkedList.addAll(b(String.format("%s[%d]", str, Integer.valueOf(i3)), objArr[i3]));
            }
        } else if (obj instanceof Set) {
            for (Object obj4 : (Set) obj) {
                linkedList.addAll(b(str, obj4));
            }
        } else {
            linkedList.add(new BasicNameValuePair(str, obj.toString()));
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a() {
        return URLEncodedUtils.format(b(), this.f9499h);
    }
}
