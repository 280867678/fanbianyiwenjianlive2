package com.seven.movie.ad.app.service;

import com.seven.movie.ad.mvp.model.entity.FuncPageNotice;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\tJ\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ4\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/seven/movie/ad/app/service/FuncPagePop;", "", "funcPageNotices", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "pageNoticeMap", "", "", "Lcom/seven/movie/ad/mvp/model/entity/FuncPageNotice;", "fetchNoticeById", "", "pageId", "alwaysShow", "", "groupBy", "", "", "list", "pageNotice", "", "module_ad_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FuncPagePop {
    private ArrayList<SessionNotice> funcPageNotices;
    private Map<Integer, FuncPageNotice> pageNoticeMap = new LinkedHashMap();

    public FuncPagePop(@NotNull ArrayList<SessionNotice> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "funcPageNotices");
        this.funcPageNotices = arrayList;
        pageNotice();
    }

    @Nullable
    public final List<SessionNotice> fetchNoticeById(int i) {
        FuncPageNotice funcPageNotice = (FuncPageNotice) this.pageNoticeMap.get(Integer.valueOf(i));
        List<SessionNotice> list = null;
        Boolean valueOf = funcPageNotice != null ? Boolean.valueOf(funcPageNotice.isPop()) : null;
        if (valueOf != null) {
            if (!valueOf.booleanValue()) {
                if (funcPageNotice != null) {
                    funcPageNotice.setPop(true);
                }
                if (funcPageNotice != null) {
                    list = funcPageNotice.getSessionNotices();
                }
                return list;
            }
        }
        return new ArrayList();
    }

    @Nullable
    public final List<SessionNotice> fetchNoticeById(int i, boolean z) {
        FuncPageNotice funcPageNotice = (FuncPageNotice) this.pageNoticeMap.get(Integer.valueOf(i));
        List<SessionNotice> list = null;
        if (z) {
            if (funcPageNotice != null) {
                list = funcPageNotice.getSessionNotices();
            }
            return list;
        }
        z = funcPageNotice != null ? Boolean.valueOf(funcPageNotice.isPop()) : false;
        if (z) {
            if (!z.booleanValue()) {
                if (funcPageNotice != null) {
                    funcPageNotice.setPop(true);
                }
                if (funcPageNotice != null) {
                    list = funcPageNotice.getSessionNotices();
                }
                return list;
            }
        }
        return new ArrayList();
    }

    private final void pageNotice() {
        Map groupBy = groupBy(this.funcPageNotices);
        Iterable keySet;
        if (groupBy != null) {
            keySet = groupBy.keySet();
        } else {
            keySet = null;
        }
        if (r2 != null) {
            for (Number intValue : r2) {
                int intValue2 = intValue.intValue();
                List list = groupBy != null ? (List) groupBy.get(Integer.valueOf(intValue2)) : null;
                FuncPageNotice funcPageNotice = new FuncPageNotice();
                funcPageNotice.setPop(false);
                funcPageNotice.setSessionNotices(list);
                this.pageNoticeMap.put(Integer.valueOf(intValue2), funcPageNotice);
            }
        }
    }

    private final Map<Integer, List<SessionNotice>> groupBy(ArrayList<SessionNotice> arrayList) {
        Map<Integer, List<SessionNotice>> linkedHashMap = new LinkedHashMap();
        for (Object next : arrayList) {
            Integer showPosition = ((SessionNotice) next).getShowPosition();
            Intrinsics.checkNotNullExpressionValue(showPosition, "it.showPosition");
            showPosition = Integer.valueOf(showPosition.intValue());
            ArrayList arrayList2 = linkedHashMap.get(showPosition);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(showPosition, arrayList2);
            }
            arrayList2.add(next);
        }
        return linkedHashMap;
    }
}
