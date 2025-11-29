package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundTextView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.SelectView;
import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.dialog.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\u0018\u0000 '2\u00020\u0001:\u0001'B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\fH\u0014J\b\u0010\u0015\u001a\u00020\fH\u0002J\u0006\u0010\u0016\u001a\u00020\fJ\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\fH\u0002J\u0006\u0010\u0019\u001a\u00020\fJ\b\u0010\u001a\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\fH\u0002J\b\u0010\u001c\u001a\u00020\fH\u0002J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010 \u001a\u00020\fH\u0002J\b\u0010!\u001a\u00020\fH\u0002J\u000e\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0005R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/seven/movie/dialog/view/FilterMovieView;", "Lcom/lxj/xpopup/impl/PartShadowPopupView;", "context", "Landroid/content/Context;", "time", "", "status", "(Landroid/content/Context;II)V", "(Landroid/content/Context;)V", "filterOnClickListener", "Lcom/seven/movie/commonservice/dialog/service/FilterOnClickListener;", "getAData", "", "getImplLayoutId", "getMData", "getPData", "getRData", "getResultData", "getUData", "getValueMoney", "init", "initAData", "initListener", "initMData", "initPData", "initPListener", "initRData", "initUData", "resetAData", "resetData", "resetMData", "resetPData", "resetRData", "resetUData", "setFilterClickListener", "setStatus", "setTime", "setmMoney", "mMoney", "Companion", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FilterMovieView extends PartShadowPopupView {
    public static final int APPLY_MOVIE = 4;
    public static final int ATTENTION = 0;
    public static final FilterMovieView$Companion Companion = new FilterMovieView$Companion(null);
    public static final int MOVIE = 3;
    public static final int RECOMMEND = 1;
    public static final int UPDATE = 2;
    private HashMap _$_findViewCache;
    private FilterOnClickListener filterOnClickListener;
    private int status;
    private int time;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public FilterMovieView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.time = 30;
    }

    public FilterMovieView(@NotNull Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.time = i;
        this.status = i2;
    }

    protected int getImplLayoutId() {
        return R.layout.m_filter_movie;
    }

    protected void init() {
        super.init();
        setStatus(this.status);
        initListener();
    }

    public final void initListener() {
        ((RoundTextView) _$_findCachedViewById(R.id.tv_reset)).setOnClickListener(new FilterMovieView$initListener$1(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_confirm)).setOnClickListener(new FilterMovieView$initListener$2(this));
    }

    public final void setStatus(int i) {
        if (i == 0) {
            initAData();
        } else if (i == 1) {
            initRData();
        } else if (i == 2) {
            initUData();
        } else if (i == 3) {
            initMData();
        } else if (i == 4) {
            initPData();
            initPListener();
        }
    }

    public final void resetData(int i) {
        if (i == 0) {
            resetAData();
        } else if (i == 1) {
            resetRData();
        } else if (i == 2) {
            resetUData();
        } else if (i == 3) {
            resetMData();
        } else if (i == 4) {
            resetPData();
        }
    }

    private final void getResultData(int i) {
        if (i == 0) {
            getAData();
        } else if (i == 1) {
            getRData();
        } else if (i == 2) {
            getUData();
        } else if (i == 3) {
            getMData();
        } else if (i == 4) {
            getPData();
        }
    }

    private final void initAData() {
        ArrayList datas = FilterDataManager.INSTANCE.getDatas(0);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_one");
        textView.setText("类型");
        textView = (TextView) _$_findCachedViewById(R.id.tv_two);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_two");
        textView.setText("同城");
        textView = (TextView) _$_findCachedViewById(R.id.tv_three);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_three");
        textView.setText("排序");
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List aStatus = FilterDataManager.INSTANCE.getAStatus();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aStatus");
        Object obj = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "selects[0]");
        selectView.setData(aStatus, ((Number) obj).intValue());
        SelectView selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_two);
        List aCity = FilterDataManager.INSTANCE.getACity();
        Intrinsics.checkNotNullExpressionValue(aCity, "aCity");
        Object obj2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "selects[1]");
        selectView2.setData(aCity, ((Number) obj2).intValue());
        selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_three);
        aCity = FilterDataManager.INSTANCE.getASorts();
        Intrinsics.checkNotNullExpressionValue(aCity, "aSorts");
        Object obj3 = datas.get(2);
        Intrinsics.checkNotNullExpressionValue(obj3, "selects[2]");
        selectView2.setData(aCity, ((Number) obj3).intValue());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_money");
        textView2.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_money);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_money");
        linearLayout.setVisibility(8);
    }

    private final void resetAData() {
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List aStatus = FilterDataManager.INSTANCE.getAStatus();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aStatus");
        selectView.setData(aStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        aStatus = FilterDataManager.INSTANCE.getACity();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aCity");
        selectView.setData(aStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_three);
        aStatus = FilterDataManager.INSTANCE.getASorts();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aSorts");
        selectView.setData(aStatus, 0);
    }

    private final void initRData() {
        ArrayList datas = FilterDataManager.INSTANCE.getDatas(1);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_one");
        textView.setText("类型");
        textView = (TextView) _$_findCachedViewById(R.id.tv_two);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_two");
        textView.setText("同城");
        textView = (TextView) _$_findCachedViewById(R.id.tv_three);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_three");
        textView.setText("排序");
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List rStatus = FilterDataManager.INSTANCE.getRStatus();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rStatus");
        Object obj = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "selects[0]");
        selectView.setData(rStatus, ((Number) obj).intValue());
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        rStatus = FilterDataManager.INSTANCE.getRCity();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rCity");
        Object obj2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "selects[1]");
        selectView.setData(rStatus, ((Number) obj2).intValue());
        SelectView selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_three);
        List rSorts = FilterDataManager.INSTANCE.getRSorts();
        Intrinsics.checkNotNullExpressionValue(rSorts, "rSorts");
        Object obj3 = datas.get(2);
        Intrinsics.checkNotNullExpressionValue(obj3, "selects[2]");
        selectView2.setData(rSorts, ((Number) obj3).intValue());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_money");
        textView2.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_money);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_money");
        linearLayout.setVisibility(8);
    }

    private final void resetRData() {
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List rStatus = FilterDataManager.INSTANCE.getRStatus();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rStatus");
        selectView.setData(rStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        rStatus = FilterDataManager.INSTANCE.getRCity();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rCity");
        selectView.setData(rStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_three);
        rStatus = FilterDataManager.INSTANCE.getRSorts();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rSorts");
        selectView.setData(rStatus, 0);
    }

    private final void initUData() {
        ArrayList datas = FilterDataManager.INSTANCE.getDatas(2);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_one");
        textView.setText("类型");
        textView = (TextView) _$_findCachedViewById(R.id.tv_two);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_two");
        textView.setText("同城");
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List uStatus = FilterDataManager.INSTANCE.getUStatus();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uStatus");
        Object obj = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "selects[0]");
        selectView.setData(uStatus, ((Number) obj).intValue());
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        uStatus = FilterDataManager.INSTANCE.getUCity();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uCity");
        Object obj2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "selects[1]");
        selectView.setData(uStatus, ((Number) obj2).intValue());
        SelectView selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_three);
        Intrinsics.checkNotNullExpressionValue(selectView2, "sv_three");
        selectView2.setVisibility(8);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_three);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_three");
        textView2.setVisibility(8);
        textView2 = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_money");
        textView2.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_money);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_money");
        linearLayout.setVisibility(8);
    }

    private final void resetUData() {
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List uStatus = FilterDataManager.INSTANCE.getUStatus();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uStatus");
        selectView.setData(uStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        uStatus = FilterDataManager.INSTANCE.getUCity();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uCity");
        selectView.setData(uStatus, 0);
    }

    private final void initMData() {
        ArrayList datas = FilterDataManager.INSTANCE.getDatas(3);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_one");
        textView.setText("类型");
        textView = (TextView) _$_findCachedViewById(R.id.tv_two);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_two");
        textView.setText("排序");
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List mStatus = FilterDataManager.INSTANCE.getMStatus();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mStatus");
        Object obj = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "selects[0]");
        selectView.setData(mStatus, ((Number) obj).intValue());
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        mStatus = FilterDataManager.INSTANCE.getMCity();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mCity");
        Object obj2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "selects[1]");
        selectView.setData(mStatus, ((Number) obj2).intValue());
        SelectView selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_three);
        Intrinsics.checkNotNullExpressionValue(selectView2, "sv_three");
        selectView2.setVisibility(8);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_three);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_three");
        textView2.setVisibility(8);
        textView2 = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_money");
        textView2.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_money);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_money");
        linearLayout.setVisibility(8);
    }

    private final void resetMData() {
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List mStatus = FilterDataManager.INSTANCE.getMStatus();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mStatus");
        selectView.setData(mStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        mStatus = FilterDataManager.INSTANCE.getMCity();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mCity");
        selectView.setData(mStatus, 0);
    }

    private final void initPData() {
        ArrayList datas = FilterDataManager.INSTANCE.getDatas(4);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_one");
        textView.setText("状态");
        textView = (TextView) _$_findCachedViewById(R.id.tv_two);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_two");
        textView.setText("排序");
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List pStatus = FilterDataManager.INSTANCE.getPStatus();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pStatus");
        Object obj = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "selects[0]");
        selectView.setData(pStatus, ((Number) obj).intValue());
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        pStatus = FilterDataManager.INSTANCE.getPSorts();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pSorts");
        Object obj2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(obj2, "selects[1]");
        selectView.setData(pStatus, ((Number) obj2).intValue());
        SelectView selectView2 = (SelectView) _$_findCachedViewById(R.id.sv_three);
        Intrinsics.checkNotNullExpressionValue(selectView2, "sv_three");
        selectView2.setVisibility(8);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_three);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_three");
        textView2.setVisibility(8);
    }

    private final void resetPData() {
        SelectView selectView = (SelectView) _$_findCachedViewById(R.id.sv_one);
        List pStatus = FilterDataManager.INSTANCE.getPStatus();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pStatus");
        selectView.setData(pStatus, 0);
        selectView = (SelectView) _$_findCachedViewById(R.id.sv_two);
        pStatus = FilterDataManager.INSTANCE.getPSorts();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pSorts");
        selectView.setData(pStatus, 0);
    }

    public final void initPListener() {
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_sub)).setOnClickListener(new FilterMovieView$initPListener$1(this));
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_add)).setOnClickListener(new FilterMovieView$initPListener$2(this));
        ((EditText) _$_findCachedViewById(R.id.tv_value)).addTextChangedListener(new FilterMovieView$initPListener$3(this));
    }

    public final void setmMoney(int i) {
        ((EditText) _$_findCachedViewById(R.id.tv_value)).setText(String.valueOf(i));
    }

    private final int getValueMoney() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.tv_value);
        Intrinsics.checkNotNullExpressionValue(editText, "tv_value");
        return Integer.parseInt(editText.getText().toString());
    }

    private final void getAData() {
        int selectData = ((SelectView) _$_findCachedViewById(R.id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(R.id.sv_two)).getSelectData();
        int selectData3 = ((SelectView) _$_findCachedViewById(R.id.sv_three)).getSelectData();
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2), Integer.valueOf(selectData3)});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getRData() {
        int selectData = ((SelectView) _$_findCachedViewById(R.id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(R.id.sv_two)).getSelectData();
        int selectData3 = ((SelectView) _$_findCachedViewById(R.id.sv_three)).getSelectData();
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2), Integer.valueOf(selectData3)});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getUData() {
        int selectData = ((SelectView) _$_findCachedViewById(R.id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(R.id.sv_two)).getSelectData();
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2)});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getMData() {
        int selectData = ((SelectView) _$_findCachedViewById(R.id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(R.id.sv_two)).getSelectData();
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2)});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getPData() {
        int selectData = ((SelectView) _$_findCachedViewById(R.id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(R.id.sv_two)).getSelectData();
        EditText editText = (EditText) _$_findCachedViewById(R.id.tv_value);
        Intrinsics.checkNotNullExpressionValue(editText, "tv_value");
        int strintToInt = NumberUtils.getStrintToInt(editText.getText().toString());
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2), Integer.valueOf(strintToInt)});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    public final void setFilterClickListener(@NotNull FilterOnClickListener filterOnClickListener) {
        Intrinsics.checkNotNullParameter(filterOnClickListener, "filterOnClickListener");
        this.filterOnClickListener = filterOnClickListener;
    }

    public final void setTime(int i) {
        this.time = i;
    }
}
