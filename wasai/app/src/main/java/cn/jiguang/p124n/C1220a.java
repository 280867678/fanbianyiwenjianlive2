package cn.jiguang.p124n;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p123m.C1219a;
import cn.jiguang.p136z.C1297e;
import com.tencent.imsdk.TIMImageElem;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.n.a */
/* loaded from: classes.dex */
public class C1220a {

    /* renamed from: cn.jiguang.n.a$a */
    /* loaded from: classes.dex */
    private static class C1221a {

        /* renamed from: a */
        HandlerThread f6222a = new HandlerThread("jg_ptm_thread");

        /* renamed from: b */
        Handler f6223b = new Handler(this.f6222a.getLooper(), new Handler.Callback() { // from class: cn.jiguang.n.a.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                Thread thread;
                if (message == null || message.what != 1 || (thread = (Thread) message.obj) == null) {
                    return false;
                }
                thread.interrupt();
                return false;
            }
        });

        /* renamed from: c */
        private int f6224c;

        /* renamed from: d */
        private String f6225d;

        C1221a(String str, int i) {
            this.f6224c = i;
            this.f6225d = str;
            this.f6222a.start();
        }

        /* renamed from: b */
        private void m19235b(byte[] bArr, int i, int i2) {
            byte[] bArr2 = {bArr[0], bArr[1], bArr[2], 0};
            Thread currentThread = Thread.currentThread();
            while (i < i2) {
                bArr2[3] = (byte) i;
                if (bArr2[3] != bArr[3]) {
                    String b = C1220a.m19237b(bArr2);
                    if (!b.equalsIgnoreCase(this.f6225d)) {
                        this.f6223b.removeCallbacksAndMessages(null);
                        Message obtainMessage = this.f6223b.obtainMessage(1);
                        obtainMessage.obj = currentThread;
                        Bundle bundle = new Bundle();
                        bundle.putString("ip", b);
                        obtainMessage.setData(bundle);
                        this.f6223b.sendMessageDelayed(obtainMessage, this.f6224c);
                        C1297e.m18803a(new String[]{"ping -c 1 -w 1 " + b}, 0);
                    }
                }
                i++;
            }
        }

        /* renamed from: a */
        void m19236a(byte[] bArr, int i, int i2) {
            m19235b(bArr, i, i2);
            this.f6222a.quit();
        }
    }

    /* renamed from: a */
    public static String m19243a(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        stringBuffer.append('.');
        stringBuffer.append((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        stringBuffer.append('.');
        stringBuffer.append((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        stringBuffer.append('.');
        stringBuffer.append((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static List<C1219a> m19241a(String str) {
        C1219a b;
        List<String> a = C1297e.m18803a(new String[]{"cat /proc/net/arp"}, 1);
        if (a == null || a.isEmpty()) {
            C0972a.m20675e("JArpHelper", "execute command failed");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : a) {
            if (!TextUtils.isEmpty(str2) && (b = m19238b(str2)) != null && b.f6220c.equals("0x2") && !str.equals(b.f6218a) && !b.f6221d.equals("00:00:00:00:00:00")) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m19240a(String str, byte[] bArr) {
        new C1221a(str, 300).m19236a(bArr, 0, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    public static byte[] m19242a(long j) {
        return new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }

    /* renamed from: b */
    private static C1219a m19238b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bytes = str.getBytes();
        C1219a aVar = new C1219a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i >= bytes.length - 1) {
                break;
            }
            i++;
            if (bytes[i] == 32) {
                int i4 = i - i2;
                if (i4 > 1) {
                    String str2 = new String(bytes, i2, i4);
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    aVar.f6221d = str2;
                                    break;
                                }
                            } else {
                                aVar.f6220c = str2;
                            }
                        } else {
                            aVar.f6219b = str2;
                        }
                    } else {
                        aVar.f6218a = str2;
                    }
                    i3++;
                }
                i2 = i + 1;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m19237b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bArr[0] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        stringBuffer.append('.');
        stringBuffer.append(bArr[1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        stringBuffer.append('.');
        stringBuffer.append(bArr[2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        stringBuffer.append('.');
        stringBuffer.append(bArr[3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        return stringBuffer.toString();
    }
}
