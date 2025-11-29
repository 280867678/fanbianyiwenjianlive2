package c.a.a;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* compiled from: RpcCache.java */
/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: j  reason: collision with root package name */
    private static final long f905j = 7346667584637656956L;

    /* renamed from: a  reason: collision with root package name */
    public byte[] f906a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, List<String>> f907b;

    /* renamed from: c  reason: collision with root package name */
    public String f908c;

    /* renamed from: d  reason: collision with root package name */
    public String f909d;

    /* renamed from: e  reason: collision with root package name */
    public long f910e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f911f;

    /* renamed from: g  reason: collision with root package name */
    public String f912g;

    /* renamed from: h  reason: collision with root package name */
    public long f913h;

    /* renamed from: i  reason: collision with root package name */
    public a f914i;

    /* compiled from: RpcCache.java */
    /* loaded from: classes.dex */
    public enum a {
        FRESH,
        NEED_UPDATE,
        TIMEOUT
    }
}
