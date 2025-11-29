package com.seven.movie.p060ad.app.service;

import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.p060ad.mvp.model.entity.FuncPageNotice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\tJ\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ4\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/ad/app/service/FuncPagePop;", "", "funcPageNotices", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "pageNoticeMap", "", "", "Lcom/seven/movie/ad/mvp/model/entity/FuncPageNotice;", "fetchNoticeById", "", "pageId", "alwaysShow", "", "groupBy", "", "", "list", "pageNotice", "", "module_ad_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.ad.app.service.FuncPagePop */
/* loaded from: classes8.dex */
public final class FuncPagePop {
    private ArrayList<SessionNotice> funcPageNotices;
    private Map<Integer, FuncPageNotice> pageNoticeMap = new LinkedHashMap();

    public FuncPagePop(@NotNull ArrayList<SessionNotice> funcPageNotices) {
        Intrinsics.checkNotNullParameter(funcPageNotices, "funcPageNotices");
        this.funcPageNotices = funcPageNotices;
        pageNotice();
    }

    @Nullable
    public final List<SessionNotice> fetchNoticeById(int i) {
        FuncPageNotice funcPageNotice = this.pageNoticeMap.get(Integer.valueOf(i));
        Boolean valueOf = funcPageNotice != null ? Boolean.valueOf(funcPageNotice.isPop()) : null;
        if (valueOf == null || valueOf.booleanValue()) {
            return new ArrayList();
        }
        if (funcPageNotice != null) {
            funcPageNotice.setPop(true);
        }
        if (funcPageNotice != null) {
            return funcPageNotice.getSessionNotices();
        }
        return null;
    }

    @Nullable
    public final List<SessionNotice> fetchNoticeById(int i, boolean z) {
        FuncPageNotice funcPageNotice = this.pageNoticeMap.get(Integer.valueOf(i));
        if (!z) {
            Boolean valueOf = funcPageNotice != null ? Boolean.valueOf(funcPageNotice.isPop()) : null;
            if (valueOf == null || valueOf.booleanValue()) {
                return new ArrayList();
            }
            if (funcPageNotice != null) {
                funcPageNotice.setPop(true);
            }
            if (funcPageNotice != null) {
                return funcPageNotice.getSessionNotices();
            }
            return null;
        } else if (funcPageNotice != null) {
            return funcPageNotice.getSessionNotices();
        } else {
            return null;
        }
    }

    private final void pageNotice() {
        Map<Integer, List<SessionNotice>> groupBy = groupBy(this.funcPageNotices);
        Set<Integer> keySet = groupBy != null ? groupBy.keySet() : null;
        if (keySet != null) {
            for (Number number : keySet) {
                int intValue = number.intValue();
                List<SessionNotice> list = groupBy != null ? groupBy.get(Integer.valueOf(intValue)) : null;
                FuncPageNotice funcPageNotice = new FuncPageNotice();
                funcPageNotice.setPop(false);
                funcPageNotice.setSessionNotices(list);
                this.pageNoticeMap.put(Integer.valueOf(intValue), funcPageNotice);
            }
        }
    }

    private final Map<Integer, List<SessionNotice>> groupBy(ArrayList<SessionNotice> arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            Integer showPosition = ((SessionNotice) obj).getShowPosition();
            Intrinsics.checkNotNullExpressionValue(showPosition, "it.showPosition");
            Integer valueOf = Integer.valueOf(showPosition.intValue());
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        return linkedHashMap;
    }
}
