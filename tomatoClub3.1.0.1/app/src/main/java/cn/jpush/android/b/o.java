package cn.jpush.android.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jiguang.api.MultiSpHelper;
import cn.jpush.a.c;
import cn.jpush.android.api.b;
import cn.jpush.android.e.g;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o {
    private static volatile o a;
    private static final Object b = new Object();
    private ConcurrentHashMap<Long, p> c = new ConcurrentHashMap<>();

    public static o a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new o();
                }
            }
        }
        return a;
    }

    private static p a(JSONObject jSONObject, p pVar) {
        if (pVar == null) {
            return null;
        }
        if (TextUtils.equals(jSONObject.optString("op"), "get")) {
            if (pVar.a == 1) {
                try {
                    JSONArray optJSONArray = jSONObject.optJSONArray("tags");
                    if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            arrayList.add(optJSONArray.getString(i));
                        }
                        if (arrayList.size() > 0) {
                            pVar.d.addAll(arrayList);
                        }
                    }
                } catch (Throwable unused) {
                }
            } else {
                String optString = jSONObject.optString("alias");
                if (optString != null) {
                    pVar.e = optString;
                }
            }
        }
        return pVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean a(Context context, int i, long j) {
        boolean z;
        if (i == 1 || i == 2) {
            long j2 = MultiSpHelper.getLong(context, "TAFreezeEndTime", -1L);
            if (j2 > 1800) {
                j2 = 0;
            }
            long j3 = MultiSpHelper.getLong(context, "TAFreezeSetTime", -1L);
            if (j2 == -1 || j3 == -1 || (System.currentTimeMillis() - j3 >= 0 && System.currentTimeMillis() - j3 <= j2)) {
                z = false;
            } else {
                MultiSpHelper.commitLong(context, "TAFreezeSetTime", -1L);
                MultiSpHelper.commitLong(context, "TAFreezeEndTime", -1L);
                z = true;
            }
            if (z) {
                n.a(context, i, b.u, j);
                return true;
            }
        }
        return false;
    }

    private boolean a(Context context, p pVar) {
        c cVar;
        if (pVar == null) {
            return false;
        }
        int i = pVar.a;
        if (i == 1) {
            cVar = n.a(context, pVar.d, pVar.c, pVar.b, pVar.g);
        } else {
            if (i == 2) {
                cVar = n.a(context, pVar.e, pVar.c, i);
            }
            return false;
        }
        if (cVar != null) {
            if (pVar.h > 200) {
                this.c.remove(Long.valueOf(pVar.c));
                n.a(context, pVar.a, b.o, pVar.c);
            } else {
                n.a(context, cVar);
                pVar.h++;
                this.c.put(Long.valueOf(pVar.c), pVar);
            }
            return true;
        }
        return false;
    }

    public final int a(long j) {
        p remove = this.c.remove(Long.valueOf(j));
        if (remove != null) {
            return remove.a;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent a(Context context, long j, int i, JSONObject jSONObject, Intent intent) {
        boolean z;
        String str;
        int i2;
        p pVar = this.c.get(Long.valueOf(j));
        this.c.remove(Long.valueOf(j));
        if (pVar == null) {
            return intent;
        }
        if (i == 1 && (i2 = pVar.h) == 0) {
            pVar.h = i2 + 1;
            if (a(context, pVar.a, pVar.c) || a(context, pVar)) {
                z = true;
                if (!z) {
                    return null;
                }
                if (i != 0) {
                    if (i == 100) {
                        long optLong = jSONObject.optLong("wait", -1L);
                        g.c("TagAliasNewProtoRetryHelper", "set tag/alias action will freeze " + optLong + " seconds");
                        int i3 = (optLong > 0L ? 1 : (optLong == 0L ? 0 : -1));
                        if (i3 > 0 && i3 >= 0) {
                            if (optLong > 1800) {
                                optLong = 1800;
                            }
                            MultiSpHelper.commitLong(context, "TAFreezeSetTime", System.currentTimeMillis());
                            MultiSpHelper.commitLong(context, "TAFreezeEndTime", optLong * 1000);
                        }
                    }
                    if (pVar.a != 0) {
                        if (i != 100) {
                            switch (i) {
                                case 1:
                                case 2:
                                    i = b.o;
                                    break;
                                case 3:
                                    i = b.p;
                                    break;
                                case 4:
                                    i = b.f23q;
                                    break;
                                case 5:
                                    i = b.r;
                                    break;
                                case 6:
                                    i = b.s;
                                    break;
                                case 7:
                                case 8:
                                    i = b.t;
                                    break;
                            }
                        } else {
                            i = b.u;
                        }
                    }
                    intent.putExtra("tagalias_errorcode", i);
                    return intent;
                }
                pVar.h = 0;
                if (pVar.b == 5) {
                    pVar.f = jSONObject.optInt("total", -1);
                    pVar.g = jSONObject.optInt("curr", -1);
                    a(jSONObject, pVar);
                }
                if (pVar != null && pVar.g < pVar.f) {
                    pVar.g++;
                    if (a(context, pVar.a, pVar.c) || a(context, pVar)) {
                        return null;
                    }
                }
                int i4 = pVar.b;
                if (i4 == 5) {
                    int i5 = pVar.a;
                    if (i5 == 1) {
                        if (pVar.d.size() > 0) {
                            intent.putStringArrayListExtra("tags", pVar.d);
                        }
                    } else if (i5 == 2 && (str = pVar.e) != null) {
                        intent.putExtra("alias", str);
                    }
                } else if (i4 == 6 && pVar.a == 1) {
                    intent.putExtra("validated", jSONObject.optBoolean("validated", false));
                }
                return intent;
            }
        }
        z = false;
        if (!z) {
        }
    }

    public final void a(int i, int i2, long j, ArrayList<String> arrayList, String str) {
        this.c.put(Long.valueOf(j), new p(this, i, i2, j, arrayList, str));
    }

    public final boolean a(int i) {
        ConcurrentHashMap<Long, p> concurrentHashMap = this.c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return true;
        }
        for (Map.Entry<Long, p> entry : this.c.entrySet()) {
            p value = entry.getValue();
            if (value != null && value.a == i) {
                return false;
            }
        }
        return true;
    }
}
