package com.kwad.sdk.core.response.a;

import com.kwad.sdk.core.response.model.AdStyleInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class c {
    public static long a(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0L;
        }
        return e(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonShowTime;
    }

    public static String b(AdTemplate adTemplate) {
        return adTemplate == null ? "" : e(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonDescription;
    }

    public static String c(AdTemplate adTemplate) {
        return adTemplate == null ? "" : e(adTemplate).playEndInfo.endTopToolBarInfo.callButtonDescription;
    }

    public static boolean d(AdTemplate adTemplate) {
        if (adTemplate != null && d.a(adTemplate)) {
            return e(adTemplate).slideClick;
        }
        return false;
    }

    public static AdStyleInfo e(AdTemplate adTemplate) {
        return d.i(adTemplate).adStyleInfo;
    }

    public static List<String> f(AdTemplate adTemplate) {
        AdStyleInfo e = e(adTemplate);
        ArrayList arrayList = new ArrayList();
        try {
            for (AdStyleInfo.ExposeTagInfo exposeTagInfo : e.extraDisplayInfo.exposeTagInfoList) {
                arrayList.add(exposeTagInfo.text);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
