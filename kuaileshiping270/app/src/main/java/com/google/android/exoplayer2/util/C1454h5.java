package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.versionedparcelable.ParcelUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.cxw.hv_m91porn.bean.BaseResult;
import com.cxw.hv_m91porn.bean.M91PornEntity;
import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.util.h5 */
/* loaded from: classes5.dex */
public class C1454h5 {
    public static BaseResult OooO00o(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        g90 OooO00o = u80.OooO00o(str);
        Iterator<i90> it = OooO00o.Ooooooo("col-xs-12 col-sm-4 col-md-3 col-lg-3").iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            i90 next = it.next();
            M91PornEntity m91PornEntity = new M91PornEntity();
            m91PornEntity.setTitle(next.Ooooooo("video-title title-truncate m-t-5").OooOO0O());
            m91PornEntity.setImgUrl(next.o0ooOOo("img").OooO0oO().OooO0oo("src"));
            m91PornEntity.setDuration(next.Ooooooo(ScriptTagPayloadReader.KEY_DURATION).OooO0oO().o0OO00O());
            String OooO0oo = next.o0ooOOo(ParcelUtils.INNER_BUNDLE_KEY).OooO0oO().OooO0oo("href");
            m91PornEntity.setViewKey(OooO0oo.substring(OooO0oo.indexOf(FlacStreamMetadata.SEPARATOR) + 1));
            m91PornEntity.setVideoUrl(OooO0oo);
            arrayList.add(m91PornEntity);
        }
        da0 OooOO0 = OooO00o.Ooooooo("pagingnav").OooOO0(ParcelUtils.INNER_BUNDLE_KEY);
        if (OooOO0.size() > 2) {
            String o0OO00O = OooOO0.get(OooOO0.size() - 2).o0OO00O();
            if (TextUtils.isDigitsOnly(o0OO00O)) {
                i = Integer.parseInt(o0OO00O);
            }
        }
        BaseResult baseResult = new BaseResult();
        baseResult.setTotalPage(Integer.valueOf(i));
        baseResult.setM91PornEntityList(arrayList);
        return baseResult;
    }

    public static List<M91PornEntity> OooO0O0(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<i90> it = u80.OooO00o(str).Ooooooo("col-xs-12 col-sm-4 col-md-3 col-lg-3").iterator();
        while (it.hasNext()) {
            i90 next = it.next();
            M91PornEntity m91PornEntity = new M91PornEntity();
            m91PornEntity.setTitle(next.Ooooooo("video-title title-truncate m-t-5").OooOO0O());
            m91PornEntity.setImgUrl(next.o0ooOOo("img").OooO0oO().OooO0oo("src"));
            m91PornEntity.setDuration(next.Ooooooo(ScriptTagPayloadReader.KEY_DURATION).OooO0oO().o0OO00O());
            String OooO0oo = next.o0ooOOo(ParcelUtils.INNER_BUNDLE_KEY).OooO0oO().OooO0oo("href");
            m91PornEntity.setViewKey(OooO0oo.substring(OooO0oo.indexOf(FlacStreamMetadata.SEPARATOR) + 1));
            m91PornEntity.setVideoUrl(OooO0oo);
            arrayList.add(m91PornEntity);
        }
        return arrayList;
    }

    public static String OooO0OO(String str) throws UnsupportedEncodingException {
        Matcher matcher = Pattern.compile("(?<=\").*?(?=\")").matcher(u80.OooO00o(str).OoooooO("player_one").o0ooOOo("script").OooO0oo());
        return matcher.find() ? u80.OooO00o(URLDecoder.decode(matcher.group(), "utf-8")).o0ooOOo(GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME).OooO0oO().OooO0oo("src") : "";
    }
}
