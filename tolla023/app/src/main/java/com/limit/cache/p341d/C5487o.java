package com.limit.cache.p341d;

import android.content.Context;
import android.net.Uri;
import com.arialyy.aria.core.Aria;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.common.HttpOption;
import com.arialyy.aria.core.download.m3u8.M3U8VodOption;
import com.arialyy.aria.core.download.target.HttpBuilderTarget;
import com.arialyy.aria.core.processor.IBandWidthUrlConverter;
import com.arialyy.aria.core.processor.IHttpFileLenAdapter;
import com.arialyy.aria.core.processor.IKeyUrlConverter;
import com.arialyy.aria.core.processor.IVodTsUrlConverter;
import com.limit.cache.p346h.C5660f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1483n;
import p063c.p089d.p090a.p093l.C1487q;

/* renamed from: com.limit.cache.d.o */
/* loaded from: classes.dex */
public class C5487o {

    /* renamed from: a */
    private static final String f23182a = "com.limit.cache.d.o";

    /* renamed from: com.limit.cache.d.o$a */
    /* loaded from: classes.dex */
    public static class C5488a implements IBandWidthUrlConverter {
        C5488a() {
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

    /* renamed from: com.limit.cache.d.o$b */
    /* loaded from: classes.dex */
    public static class C5489b implements IHttpFileLenAdapter {
        C5489b() {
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

    /* renamed from: com.limit.cache.d.o$c */
    /* loaded from: classes.dex */
    public static class C5490c implements IKeyUrlConverter {
        C5490c() {
        }

        @Override // com.arialyy.aria.core.processor.IKeyUrlConverter
        public String convert(String str, String str2, String str3) {
            String str4 = C5487o.f23182a;
            C1474g.m21706c(str4, str + "-----" + str3);
            Uri parse = Uri.parse(str);
            if (str3.startsWith("http")) {
                return str3;
            }
            return parse.getScheme() + "://" + parse.getAuthority() + str3;
        }
    }

    /* renamed from: com.limit.cache.d.o$d */
    /* loaded from: classes.dex */
    public static class C5491d implements IVodTsUrlConverter {
        C5491d() {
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
    public static void m8212b(AbsEntity absEntity, Context context) {
        C1487q.m21655b(f23182a, "删除任务");
        if (absEntity != null) {
            Aria.download(context).load(absEntity.getId()).cancel(true);
        }
    }

    /* renamed from: c */
    public static long m8211c(String str, String str2, Context context) {
        HttpBuilderTarget load = Aria.download(context).load(str2);
        return load.setFilePath(C1483n.m21663e() + "/" + str + ".mp4").ignoreFilePathOccupy().option(m8209e()).m3u8VodOption(m8208f()).create();
    }

    /* renamed from: d */
    public static AbsEntity m8210d(String str, Context context) {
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
    private static HttpOption m8209e() {
        HttpOption httpOption = new HttpOption();
        httpOption.setFileLenAdapter(new C5489b());
        httpOption.addHeader("Connection", "keep-alive");
        return httpOption;
    }

    /* renamed from: f */
    private static M3U8VodOption m8208f() {
        M3U8VodOption m3U8VodOption = new M3U8VodOption();
        m3U8VodOption.merge(true);
        m3U8VodOption.ignoreFailureTs();
        m3U8VodOption.setKeyUrlConverter(new C5490c());
        m3U8VodOption.setMergeHandler(new C5660f0());
        m3U8VodOption.setUseDefConvert(false);
        m3U8VodOption.setBandWidthUrlConverter(new C5488a());
        m3U8VodOption.setVodTsUrlConvert(new C5491d());
        return m3U8VodOption;
    }

    /* renamed from: g */
    public static void m8207g(AbsEntity absEntity, Context context) {
        C1487q.m21655b(f23182a, "暂停下载");
        Aria.download(context).load(absEntity.getId()).m3u8VodOption(m8208f()).stop();
    }

    /* renamed from: h */
    public static void m8206h(AbsEntity absEntity, Context context) {
        C1487q.m21655b(f23182a, "开始下载");
        Aria.download(context).load(absEntity.getId()).m3u8VodOption(m8208f()).resume(false);
    }
}
