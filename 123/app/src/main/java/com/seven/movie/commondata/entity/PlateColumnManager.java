package com.seven.movie.commondata.entity;

import android.util.ArrayMap;
import com.common.use.util.GsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\tJ\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0013J\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0013J\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0013J\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0013J2\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0012j\b\u0012\u0004\u0012\u00020\u000b`\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019J\u0006\u0010\u001b\u001a\u00020\u0004J&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0012j\b\u0012\u0004\u0012\u00020\u000b`\u00132\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u0006\u0010\u001d\u001a\u00020\u0004J\u0016\u0010\u001e\u001a\u00020\t2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u0016\u0010\u001f\u001a\u00020\t2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u001e\u0010 \u001a\u00020!2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\"\u001a\u00020!2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u000e\u0010#\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\rJ\u0016\u0010&\u001a\u00020\t2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u0016\u0010(\u001a\u00020\t2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u0016\u0010)\u001a\u00020\t2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019J\u0006\u0010*\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/seven/movie/commondata/entity/PlateColumnManager;", "", "()V", "PALATE_DEFAULT_KEY", "", "PALATE_DEFAULT_MORE_KEY", "PALATE_KEY", "PALATE_MORE_KEY", "addMorePlateColumnInfo", "", "plateColumn", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "index", "", "addPlateColumnInfo", "clearMorePlateColumnInfo", "clearPlateColumnInfo", "fetchDefaultPlateColumn", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fetchMoreDefaultPlateColumnInfo", "fetchMorePlateColumnInfo", "fetchPlateColumnInfo", "filterPListFilterData", "mPlateColumns", "", "cachePListFilterData", "getMorePlateKey", "getNewDatas", "getPlateKey", "handleNewData", "handlePlateColumnData", "isContainsPlateColumn", "", "isNewData", "removeMorePlateColumnInfo", "position", "removePlateColumnInfo", "saveMorePlateColumnInfo", "plateColumns", "savePlateColumnDefaultInfo", "savePlateColumnInfo", "setMoreNotNewData", "CommonData_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class PlateColumnManager {
    public static final PlateColumnManager INSTANCE = new PlateColumnManager();
    private static final String PALATE_DEFAULT_KEY = "palate_default_key";
    private static final String PALATE_DEFAULT_MORE_KEY = "palate_default_more_key";
    private static final String PALATE_KEY = "palate_key";
    private static final String PALATE_MORE_KEY = "palate_more_key";

    private PlateColumnManager() {
    }

    public final void savePlateColumnInfo(@Nullable List<? extends PlateColumn> list) {
        if (list == null || list.isEmpty()) {
            SessionManager.getDefault().putCommonCache(getPlateKey(), GsonUtils.toJson(new ArrayList()));
        } else {
            SessionManager.getDefault().putCommonCache(getPlateKey(), GsonUtils.toJson(list));
        }
    }

    public final void savePlateColumnDefaultInfo(@Nullable List<? extends PlateColumn> list) {
        if (list == null || list.isEmpty()) {
            SessionManager.getDefault().putCommonCache(PALATE_DEFAULT_KEY, GsonUtils.toJson(new ArrayList()));
            SessionManager.getDefault().putCommonCache(PALATE_DEFAULT_MORE_KEY, GsonUtils.toJson(new ArrayList()));
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PlateColumn) obj).isPresetFlag()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            PlateColumn plateColumn = (PlateColumn) obj2;
            if (!plateColumn.isPresetFlag() && plateColumn.isPersonalityFlag()) {
                arrayList2.add(obj2);
            }
        }
        SessionManager.getDefault().putCommonCache(PALATE_DEFAULT_KEY, GsonUtils.toJson(arrayList));
        SessionManager.getDefault().putCommonCache(PALATE_DEFAULT_MORE_KEY, GsonUtils.toJson(arrayList2));
    }

    public final void addPlateColumnInfo(@NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
        if (fetchPlateColumnInfo == null || fetchPlateColumnInfo.isEmpty()) {
            fetchPlateColumnInfo = new ArrayList<>();
        }
        fetchPlateColumnInfo.add(plateColumn);
        SessionManager.getDefault().putCommonCache(getPlateKey(), GsonUtils.toJson(fetchPlateColumnInfo));
    }

    @Nullable
    public final ArrayList<PlateColumn> fetchPlateColumnInfo() {
        ArrayList<PlateColumn> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(getPlateKey()), new TypeToken<ArrayList<PlateColumn>>() { // from class: com.seven.movie.commondata.entity.PlateColumnManager$fetchPlateColumnInfo$plateColumns$1
        }.getType());
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    @Nullable
    public final ArrayList<PlateColumn> fetchDefaultPlateColumn() {
        ArrayList<PlateColumn> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(PALATE_DEFAULT_KEY), new TypeToken<ArrayList<PlateColumn>>() { // from class: com.seven.movie.commondata.entity.PlateColumnManager$fetchDefaultPlateColumn$plateColumns$1
        }.getType());
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    public final void removePlateColumnInfo(int i) {
        ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
        if (fetchPlateColumnInfo != null && (!fetchPlateColumnInfo.isEmpty()) && fetchPlateColumnInfo.size() > i) {
            fetchPlateColumnInfo.remove(i);
        }
        savePlateColumnInfo(fetchPlateColumnInfo);
    }

    public final void saveMorePlateColumnInfo(@Nullable List<? extends PlateColumn> list) {
        if (list == null || list.isEmpty()) {
            SessionManager.getDefault().putCommonCache(getMorePlateKey(), GsonUtils.toJson(new ArrayList()));
        } else {
            SessionManager.getDefault().putCommonCache(getMorePlateKey(), GsonUtils.toJson(list));
        }
    }

    public final void addMorePlateColumnInfo(@NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        addMorePlateColumnInfo(-1, plateColumn);
    }

    public final void addMorePlateColumnInfo(int i, @NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
        if (fetchMorePlateColumnInfo == null || fetchMorePlateColumnInfo.isEmpty()) {
            fetchMorePlateColumnInfo = new ArrayList<>();
        }
        if (i == -1) {
            fetchMorePlateColumnInfo.add(plateColumn);
        } else {
            fetchMorePlateColumnInfo.add(i, plateColumn);
        }
        SessionManager.getDefault().putCommonCache(getMorePlateKey(), GsonUtils.toJson(fetchMorePlateColumnInfo));
    }

    @Nullable
    public final ArrayList<PlateColumn> fetchMorePlateColumnInfo() {
        ArrayList<PlateColumn> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(getMorePlateKey()), new TypeToken<ArrayList<PlateColumn>>() { // from class: com.seven.movie.commondata.entity.PlateColumnManager$fetchMorePlateColumnInfo$plateColumns$1
        }.getType());
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    @Nullable
    public final ArrayList<PlateColumn> fetchMoreDefaultPlateColumnInfo() {
        ArrayList<PlateColumn> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(PALATE_DEFAULT_MORE_KEY), new TypeToken<ArrayList<PlateColumn>>() { // from class: com.seven.movie.commondata.entity.PlateColumnManager$fetchMoreDefaultPlateColumnInfo$plateColumns$1
        }.getType());
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    public final void removeMorePlateColumnInfo(int i) {
        ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
        if (fetchMorePlateColumnInfo != null && (!fetchMorePlateColumnInfo.isEmpty()) && fetchMorePlateColumnInfo.size() > i) {
            fetchMorePlateColumnInfo.remove(i);
        }
        saveMorePlateColumnInfo(fetchMorePlateColumnInfo);
    }

    public final void removeMorePlateColumnInfo(@NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
        if (fetchMorePlateColumnInfo != null) {
            if (!fetchMorePlateColumnInfo.isEmpty()) {
                Iterator<PlateColumn> it2 = fetchMorePlateColumnInfo.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "plateColumns.iterator()");
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    PlateColumn next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    if (next.getPlateId() == plateColumn.getPlateId()) {
                        it2.remove();
                        break;
                    }
                }
            }
            saveMorePlateColumnInfo(fetchMorePlateColumnInfo);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void clearMorePlateColumnInfo() {
        SessionManager.getDefault().clearCommonKey(getMorePlateKey());
    }

    public final void clearPlateColumnInfo() {
        SessionManager.getDefault().clearCommonKey(getPlateKey());
    }

    @NotNull
    public final String getPlateKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(PALATE_KEY);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        sb.append(sessionBrand != null ? Integer.valueOf(sessionBrand.getId()) : null);
        return sb.toString();
    }

    @NotNull
    public final String getMorePlateKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(PALATE_MORE_KEY);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        sb.append(sessionBrand != null ? Integer.valueOf(sessionBrand.getId()) : null);
        return sb.toString();
    }

    @NotNull
    public final ArrayList<PlateColumn> filterPListFilterData(@NotNull List<? extends PlateColumn> mPlateColumns, @NotNull List<? extends PlateColumn> cachePListFilterData) {
        Intrinsics.checkNotNullParameter(mPlateColumns, "mPlateColumns");
        Intrinsics.checkNotNullParameter(cachePListFilterData, "cachePListFilterData");
        ArrayList<PlateColumn> arrayList = new ArrayList<>();
        for (PlateColumn plateColumn : mPlateColumns) {
            int size = cachePListFilterData.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                if (plateColumn.getPlateId() == ((PlateColumn) cachePListFilterData.get(i)).getPlateId()) {
                    z = true;
                }
            }
            if (!z) {
                arrayList.add(plateColumn);
            }
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<PlateColumn> getNewDatas(@Nullable List<? extends PlateColumn> list) {
        ArrayList<PlateColumn> arrayList;
        ArrayList<PlateColumn> arrayList2 = new ArrayList<>();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PlateColumn plateColumn = (PlateColumn) obj;
                if (plateColumn.isPresetFlag() || plateColumn.isPersonalityFlag()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayMap arrayMap = new ArrayMap();
            ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
            ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
            if (fetchPlateColumnInfo != null) {
                for (PlateColumn plateColumn2 : fetchPlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn2.getPlateId()), plateColumn2);
                }
            }
            if (fetchMorePlateColumnInfo != null) {
                for (PlateColumn plateColumn3 : fetchMorePlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn3.getPlateId()), plateColumn3);
                }
            }
            for (PlateColumn plateColumn4 : arrayList) {
                if (!arrayMap.keySet().contains(Integer.valueOf(plateColumn4.getPlateId())) && plateColumn4.isPresetFlag()) {
                    arrayList2.add(plateColumn4);
                }
            }
            return arrayList2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void setMoreNotNewData() {
        ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
        if (fetchMorePlateColumnInfo != null) {
            for (PlateColumn plateColumn : fetchMorePlateColumnInfo) {
                if (plateColumn.isNew()) {
                    plateColumn.setNew(false);
                }
            }
        }
        saveMorePlateColumnInfo(fetchMorePlateColumnInfo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        r1 = kotlin.collections.CollectionsKt__CollectionsKt.getIndices(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isContainsPlateColumn(@org.jetbrains.annotations.Nullable java.util.List<? extends com.seven.movie.commondata.entity.rep.PlateColumn> r6, @org.jetbrains.annotations.NotNull com.seven.movie.commondata.entity.rep.PlateColumn r7) {
        /*
            r5 = this;
            java.lang.String r0 = "plateColumn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            if (r6 == 0) goto L_0x000f
            kotlin.ranges.IntRange r1 = kotlin.collections.CollectionsKt.getIndices(r6)
            if (r1 == 0) goto L_0x000f
            goto L_0x0014
        L_0x000f:
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r1.<init>(r0, r0)
        L_0x0014:
            int r2 = r1.getFirst()
            int r1 = r1.getLast()
            if (r2 > r1) goto L_0x0039
        L_0x001e:
            int r3 = r7.getPlateId()
            if (r6 == 0) goto L_0x0034
            java.lang.Object r4 = r6.get(r2)
            com.seven.movie.commondata.entity.rep.PlateColumn r4 = (com.seven.movie.commondata.entity.rep.PlateColumn) r4
            if (r4 == 0) goto L_0x0034
            int r4 = r4.getPlateId()
            if (r3 != r4) goto L_0x0034
            r6 = 1
            return r6
        L_0x0034:
            if (r2 == r1) goto L_0x0039
            int r2 = r2 + 1
            goto L_0x001e
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commondata.entity.PlateColumnManager.isContainsPlateColumn(java.util.List, com.seven.movie.commondata.entity.rep.PlateColumn):boolean");
    }

    public final void handlePlateColumnData(@Nullable List<? extends PlateColumn> list) {
        List<? extends PlateColumn> list2;
        Iterator<PlateColumn> it2 = null;
        if (list != null) {
            list2 = new ArrayList<>();
            for (Object obj : list) {
                PlateColumn plateColumn = (PlateColumn) obj;
                if (plateColumn.isPresetFlag() || plateColumn.isPersonalityFlag()) {
                    list2.add(obj);
                }
            }
        } else {
            list2 = null;
        }
        if (list2 != null) {
            ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
            if (fetchPlateColumnInfo == null || fetchPlateColumnInfo.isEmpty()) {
                savePlateColumnInfo(fetchDefaultPlateColumn());
                saveMorePlateColumnInfo(fetchMoreDefaultPlateColumnInfo());
                return;
            }
            Iterator<PlateColumn> it3 = fetchPlateColumnInfo.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "plateColumns.iterator()");
            while (it3.hasNext()) {
                PlateColumn next = it3.next();
                Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                if (!isContainsPlateColumn(list2, next)) {
                    it3.remove();
                }
            }
            ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
            if (fetchMorePlateColumnInfo != null) {
                it2 = fetchMorePlateColumnInfo.iterator();
            }
            while (it2 != null && it2.hasNext()) {
                PlateColumn next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "iteratorMore.next()");
                if (!isContainsPlateColumn(list2, next2)) {
                    it2.remove();
                }
            }
            saveMorePlateColumnInfo(fetchMorePlateColumnInfo);
            ArrayList<PlateColumn> newDatas = getNewDatas(list);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : newDatas) {
                PlateColumn plateColumn2 = (PlateColumn) obj2;
                if (plateColumn2.isPresetFlag() && !plateColumn2.isPersonalityFlag()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : newDatas) {
                PlateColumn plateColumn3 = (PlateColumn) obj3;
                if (plateColumn3.isPresetFlag() && plateColumn3.isPersonalityFlag()) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : fetchPlateColumnInfo) {
                PlateColumn plateColumn4 = (PlateColumn) obj4;
                if (plateColumn4.isPresetFlag() && !plateColumn4.isPersonalityFlag()) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList<PlateColumn> filterPListFilterData = filterPListFilterData(fetchPlateColumnInfo, arrayList3);
            Iterator it4 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "listFilterData.iterator()");
            while (it4.hasNext()) {
                Object next3 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next3, "filterIterator.next()");
                if (isContainsPlateColumn(arrayList3, (PlateColumn) next3)) {
                    it4.remove();
                }
            }
            arrayList3.addAll(arrayList);
            Iterator it5 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it5, "listPFilterData.iterator()");
            while (it5.hasNext()) {
                Object next4 = it5.next();
                Intrinsics.checkNotNullExpressionValue(next4, "filterPIterator.next()");
                if (isContainsPlateColumn(filterPListFilterData, (PlateColumn) next4)) {
                    it5.remove();
                }
            }
            filterPListFilterData.addAll(arrayList2);
            arrayList3.addAll(filterPListFilterData);
            savePlateColumnInfo(arrayList3);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void handleNewData(@Nullable List<? extends PlateColumn> list) {
        ArrayList<PlateColumn> arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PlateColumn plateColumn = (PlateColumn) obj;
                if (plateColumn.isPresetFlag() || plateColumn.isPersonalityFlag()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayMap arrayMap = new ArrayMap();
            ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
            ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
            if (fetchPlateColumnInfo != null) {
                for (PlateColumn plateColumn2 : fetchPlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn2.getPlateId()), plateColumn2);
                }
            }
            if (fetchMorePlateColumnInfo != null) {
                for (PlateColumn plateColumn3 : fetchMorePlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn3.getPlateId()), plateColumn3);
                }
            }
            setMoreNotNewData();
            for (PlateColumn plateColumn4 : arrayList) {
                if (!arrayMap.keySet().contains(Integer.valueOf(plateColumn4.getPlateId()))) {
                    plateColumn4.setNew(true);
                    INSTANCE.addMorePlateColumnInfo(0, plateColumn4);
                }
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final boolean isNewData(@Nullable List<? extends PlateColumn> list) {
        ArrayList<PlateColumn> arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PlateColumn plateColumn = (PlateColumn) obj;
                if (plateColumn.isPresetFlag() || plateColumn.isPersonalityFlag()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayMap arrayMap = new ArrayMap();
            ArrayList<PlateColumn> fetchPlateColumnInfo = fetchPlateColumnInfo();
            ArrayList<PlateColumn> fetchMorePlateColumnInfo = fetchMorePlateColumnInfo();
            if (fetchPlateColumnInfo != null) {
                for (PlateColumn plateColumn2 : fetchPlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn2.getPlateId()), plateColumn2);
                }
            }
            if (fetchMorePlateColumnInfo != null) {
                for (PlateColumn plateColumn3 : fetchMorePlateColumnInfo) {
                    arrayMap.put(Integer.valueOf(plateColumn3.getPlateId()), plateColumn3);
                }
            }
            for (PlateColumn plateColumn4 : arrayList) {
                if (!arrayMap.keySet().contains(Integer.valueOf(plateColumn4.getPlateId()))) {
                    return true;
                }
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }
}
