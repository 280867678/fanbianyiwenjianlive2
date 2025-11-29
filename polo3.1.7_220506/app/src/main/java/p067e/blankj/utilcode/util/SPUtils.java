package p067e.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import com.blankj.utilcode.util.Utils;
import java.util.HashMap;
import java.util.Map;

@SuppressLint({"ApplySharedPref"})
/* renamed from: e.b.a.b.m */
/* loaded from: classes.dex */
public final class SPUtils {

    /* renamed from: b */
    public static final Map<String, SPUtils> f12157b = new HashMap();

    /* renamed from: a */
    public SharedPreferences f12158a;

    public SPUtils(String str, int i) {
        this.f12158a = Utils.m21318c().getSharedPreferences(str, i);
    }

    /* renamed from: a */
    public static SPUtils m10252a() {
        return m10236c("", 0);
    }

    /* renamed from: c */
    public static SPUtils m10236c(String str, int i) {
        if (m10233e(str)) {
            str = "spUtils";
        }
        SPUtils mVar = f12157b.get(str);
        if (mVar == null) {
            synchronized (SPUtils.class) {
                mVar = f12157b.get(str);
                if (mVar == null) {
                    mVar = new SPUtils(str, i);
                    f12157b.put(str, mVar);
                }
            }
        }
        return mVar;
    }

    /* renamed from: d */
    public static SPUtils m10234d(String str) {
        return m10236c(str, 0);
    }

    /* renamed from: e */
    public static boolean m10233e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public void m10239b(@NonNull String str, String str2) {
        if (str != null) {
            m10245a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10245a(@NonNull String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12158a.edit().putString(str, str2).commit();
        } else {
            this.f12158a.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: b */
    public void m10241b(@NonNull String str, int i) {
        if (str != null) {
            m10249a(str, i, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public String m10246a(@NonNull String str, String str2) {
        if (str != null) {
            return this.f12158a.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m10240b(@NonNull String str, long j) {
        if (str != null) {
            m10247a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10249a(@NonNull String str, int i, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12158a.edit().putInt(str, i).commit();
        } else {
            this.f12158a.edit().putInt(str, i).apply();
        }
    }

    /* renamed from: b */
    public long m10242b(@NonNull String str) {
        if (str != null) {
            return m10248a(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public String m10237c(@NonNull String str) {
        if (str != null) {
            return m10246a(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public void m10238b(@NonNull String str, boolean z) {
        if (str != null) {
            m10243a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public int m10250a(@NonNull String str, int i) {
        if (str != null) {
            return this.f12158a.getInt(str, i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public void m10235c(@NonNull String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12158a.edit().remove(str).commit();
        } else {
            this.f12158a.edit().remove(str).apply();
        }
    }

    /* renamed from: a */
    public void m10247a(@NonNull String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f12158a.edit().putLong(str, j).commit();
        } else {
            this.f12158a.edit().putLong(str, j).apply();
        }
    }

    /* renamed from: a */
    public long m10248a(@NonNull String str, long j) {
        if (str != null) {
            return this.f12158a.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10243a(@NonNull String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f12158a.edit().putBoolean(str, z).commit();
        } else {
            this.f12158a.edit().putBoolean(str, z).apply();
        }
    }

    /* renamed from: a */
    public boolean m10251a(@NonNull String str) {
        if (str != null) {
            return m10244a(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public boolean m10244a(@NonNull String str, boolean z) {
        if (str != null) {
            return this.f12158a.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }
}
