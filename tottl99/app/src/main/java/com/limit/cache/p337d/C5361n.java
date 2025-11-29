package com.limit.cache.p337d;

import android.content.Context;
import android.net.Uri;
import com.arialyy.aria.core.Aria;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.common.HttpOption;
import com.arialyy.aria.core.download.m3u8.M3U8VodOption;
import com.arialyy.aria.core.processor.IBandWidthUrlConverter;
import com.arialyy.aria.core.processor.IHttpFileLenAdapter;
import com.arialyy.aria.core.processor.IKeyUrlConverter;
import com.arialyy.aria.core.processor.IVodTsUrlConverter;
import com.blankj.utilcode.util.C3364g;
import com.limit.cache.p341h.C5495a0;
import com.limit.cache.p341h.C5508k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1449m;
import p063c.p089d.p090a.p093l.C1453p;

/* renamed from: com.limit.cache.d.n */
/* loaded from: classes.dex */
public class C5361n {

    /* renamed from: a */
    private static final String f20749a = "com.limit.cache.d.n";

    /* renamed from: com.limit.cache.d.n$a */
    /* loaded from: classes.dex */
    public static class C5362a implements IBandWidthUrlConverter {
        C5362a() {
        }

        @Override // com.arialyy.aria.core.processor.IBandWidthUrlConverter
        public String convert(String str, String str2) {
            Uri parse = Uri.parse(str);
            String str3 = parse.getScheme() + "://" + parse.getAuthority();
            if (!str3.endsWith("/") && !str2.startsWith("/")) {
                str2 = "/" + str2;
            }
            return str3 + str2;
        }
    }

    /* renamed from: com.limit.cache.d.n$b */
    /* loaded from: classes.dex */
    public static class C5363b implements IHttpFileLenAdapter {
        C5363b() {
        }

        @Override // com.arialyy.aria.core.processor.IHttpFileLenAdapter
        public long handleFileLen(Map<String, List<String>> map) {
            List<String> list = map.get("Content-Length");
            if (list == null || list.isEmpty()) {
                return -1L;
            }
            return Long.parseLong(list.get(0));
        }
    }

    /* renamed from: com.limit.cache.d.n$c */
    /* loaded from: classes.dex */
    public static class C5364c implements IKeyUrlConverter {
        C5364c() {
        }

        @Override // com.arialyy.aria.core.processor.IKeyUrlConverter
        public String convert(String str, String str2, String str3) {
            String str4 = C5361n.f20749a;
            C1441g.m7355c(str4, str + "-----" + str3);
            Uri parse = Uri.parse(str);
            if (str3.startsWith("http")) {
                return str3;
            }
            return parse.getScheme() + "://" + parse.getAuthority() + str3;
        }
    }

    /* renamed from: com.limit.cache.d.n$d */
    /* loaded from: classes.dex */
    public static class C5365d implements IVodTsUrlConverter {
        C5365d() {
        }

        @Override // com.arialyy.aria.core.processor.IVodTsUrlConverter
        public List<String> convert(String str, List<String> list) {
            Uri parse = Uri.parse(str);
            ArrayList arrayList = new ArrayList();
            for (String str2 : list) {
                if (!str2.startsWith("http")) {
                    StringBuilder sb = new StringBuilder();
                    String lastPathSegment = parse.getLastPathSegment();
                    Objects.requireNonNull(lastPathSegment);
                    sb.append(str.replace(lastPathSegment, ""));
                    sb.append("/");
                    sb.append(str2);
                    str2 = sb.toString();
                }
                arrayList.add(str2);
            }
            return arrayList;
        }
    }

    /* renamed from: b */
    public static void m23917b(AbsEntity absEntity, Context context) {
        C1453p.m7404b(f20749a, "删除任务");
        if (absEntity != null) {
            Aria.download(context).load(absEntity.getId()).cancel(true);
        }
    }

    /* renamed from: c */
    public static long m23918c(String str, String str2, Context context) {
        String str3 = C1449m.m7391b() + "/" + System.currentTimeMillis();
        C3364g.m15440b(str3);
        String str4 = str3 + "/" + str + ".mp4";
        C1441g.m7353a("本地地址：" + str4);
        return Aria.download(context).load(str2).setFilePath(str4).ignoreFilePathOccupy().option(m23920e()).m3u8VodOption(m23921f()).create();
    }

    /* renamed from: d */
    public static AbsEntity m23919d(String str, Context context) {
        List<AbsEntity> totalTaskList = Aria.download(context).getTotalTaskList();
        AtomicReference atomicReference = new AtomicReference();
        if (totalTaskList != null && !totalTaskList.isEmpty()) {
            Iterator<AbsEntity> it = totalTaskList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbsEntity next = it.next();
                if (next.getKey().equals(str)) {
                    atomicReference.set(next);
                    break;
                }
            }
        } else {
            atomicReference.set((AbsEntity) Aria.download(context).getDownloadEntity(str));
        }
        return (AbsEntity) atomicReference.get();
    }

    /* renamed from: e */
    private static HttpOption m23920e() {
        HttpOption httpOption = new HttpOption();
        httpOption.setFileLenAdapter(new C5363b());
        httpOption.addHeader("Connection", "keep-alive");
        for (Map.Entry<String, String> entry : C5508k.m24457g().entrySet()) {
            httpOption.addHeader(entry.getKey(), entry.getValue());
        }
        return httpOption;
    }

    /* renamed from: f */
    private static M3U8VodOption m23921f() {
        M3U8VodOption m3U8VodOption = new M3U8VodOption();
        m3U8VodOption.merge(true);
        m3U8VodOption.ignoreFailureTs();
        m3U8VodOption.setKeyUrlConverter(new C5364c());
        m3U8VodOption.setMergeHandler(new C5495a0());
        m3U8VodOption.setUseDefConvert(false);
        m3U8VodOption.setBandWidthUrlConverter(new C5362a());
        m3U8VodOption.setVodTsUrlConvert(new C5365d());
        return m3U8VodOption;
    }

    /* renamed from: g */
    public static void m23922g(AbsEntity absEntity, Context context) {
        C1453p.m7404b(f20749a, "暂停下载");
        Aria.download(context).load(absEntity.getId()).m3u8VodOption(m23921f()).stop();
    }

    /* renamed from: h */
    public static void m23923h(AbsEntity absEntity, Context context) {
        C1453p.m7404b(f20749a, "开始下载");
        Aria.download(context).load(absEntity.getId()).option(m23920e()).m3u8VodOption(m23921f()).resume(false);
    }
}
