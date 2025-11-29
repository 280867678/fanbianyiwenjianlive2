package tencent.p740x3;

import android.util.Base64;
import com.umeng.commonsdk.proguard.TType;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: tencent.x3.t4 */
/* loaded from: classes.dex */
public final class C6599t4 implements AbstractC6480k7<C6481l> {
    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6481l lVar) {
        C6481l lVar2 = lVar;
        boolean z = lVar2.f24382b;
        Map<EnumC6490m, String> map = lVar2.f24381a;
        if (!(map == null || map.size() == 0)) {
            C6555q2.m1529a().m1528b(new C6488l6(new C6498m6(map, z)));
        }
        Map<EnumC6490m, String> map2 = lVar2.f24381a;
        HashMap hashMap = new HashMap();
        for (Map.Entry<EnumC6490m, String> entry : map2.entrySet()) {
            if (entry.getKey().equals(EnumC6490m.AndroidInstallationId)) {
                byte[] decode = Base64.decode(entry.getValue(), 2);
                StringBuilder sb = new StringBuilder(decode.length * 2);
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                for (byte b : decode) {
                    sb.append(cArr[(byte) ((b & 240) >> 4)]);
                    sb.append(cArr[(byte) (b & TType.f4285m)]);
                }
                hashMap.put(entry.getKey().name(), sb.toString().toUpperCase(Locale.getDefault()));
            } else {
                hashMap.put(entry.getKey().name(), entry.getValue());
            }
        }
        C6537p0.m1545a();
        String str = "IdProvider" + lVar2.f24381a;
    }
}
