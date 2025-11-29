package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundTextView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.SelectView;
import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.dialog.C4417R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\u0018\u0000 '2\u00020\u0001:\u0001'B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\fH\u0014J\b\u0010\u0015\u001a\u00020\fH\u0002J\u0006\u0010\u0016\u001a\u00020\fJ\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\fH\u0002J\u0006\u0010\u0019\u001a\u00020\fJ\b\u0010\u001a\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\fH\u0002J\b\u0010\u001c\u001a\u00020\fH\u0002J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010 \u001a\u00020\fH\u0002J\b\u0010!\u001a\u00020\fH\u0002J\u000e\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0005R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m104d2 = {"Lcom/seven/movie/dialog/view/FilterMovieView;", "Lcom/lxj/xpopup/impl/PartShadowPopupView;", "context", "Landroid/content/Context;", AopConstants.TIME_KEY, "", "status", "(Landroid/content/Context;II)V", "(Landroid/content/Context;)V", "filterOnClickListener", "Lcom/seven/movie/commonservice/dialog/service/FilterOnClickListener;", "getAData", "", "getImplLayoutId", "getMData", "getPData", "getRData", "getResultData", "getUData", "getValueMoney", "init", "initAData", "initListener", "initMData", "initPData", "initPListener", "initRData", "initUData", "resetAData", "resetData", "resetMData", "resetPData", "resetRData", "resetUData", "setFilterClickListener", "setStatus", "setTime", "setmMoney", "mMoney", "Companion", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class FilterMovieView extends PartShadowPopupView {
    public static final int APPLY_MOVIE = 4;
    public static final int ATTENTION = 0;
    public static final Companion Companion = new Companion(null);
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterMovieView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.time = 30;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/dialog/view/FilterMovieView$Companion;", "", "()V", "APPLY_MOVIE", "", "ATTENTION", PhotoAlbumq.MOVIE, "RECOMMEND", "UPDATE", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterMovieView(@NotNull Context context, int i, int i2) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.time = i;
        this.status = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_filter_movie;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        setStatus(this.status);
        initListener();
    }

    public final void initListener() {
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_reset)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.FilterMovieView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                FilterMovieView filterMovieView = FilterMovieView.this;
                i = filterMovieView.status;
                filterMovieView.resetData(i);
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.FilterMovieView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                FilterMovieView filterMovieView = FilterMovieView.this;
                i = filterMovieView.status;
                filterMovieView.getResultData(i);
                FilterMovieView.this.dismiss();
            }
        });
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void getResultData(int i) {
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
        ArrayList<Integer> datas = FilterDataManager.INSTANCE.getDatas(0);
        TextView tv_one = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_one);
        Intrinsics.checkNotNullExpressionValue(tv_one, "tv_one");
        tv_one.setText("类型");
        TextView tv_two = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_two);
        Intrinsics.checkNotNullExpressionValue(tv_two, "tv_two");
        tv_two.setText("同城");
        TextView tv_three = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_three);
        Intrinsics.checkNotNullExpressionValue(tv_three, "tv_three");
        tv_three.setText("排序");
        List<String> aStatus = FilterDataManager.INSTANCE.getAStatus();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aStatus");
        Integer num = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(num, "selects[0]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(aStatus, num.intValue());
        List<String> aCity = FilterDataManager.INSTANCE.getACity();
        Intrinsics.checkNotNullExpressionValue(aCity, "aCity");
        Integer num2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(num2, "selects[1]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(aCity, num2.intValue());
        List<String> aSorts = FilterDataManager.INSTANCE.getASorts();
        Intrinsics.checkNotNullExpressionValue(aSorts, "aSorts");
        Integer num3 = datas.get(2);
        Intrinsics.checkNotNullExpressionValue(num3, "selects[2]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).setData(aSorts, num3.intValue());
        TextView tv_money = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setVisibility(8);
        LinearLayout ll_money = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_money);
        Intrinsics.checkNotNullExpressionValue(ll_money, "ll_money");
        ll_money.setVisibility(8);
    }

    private final void resetAData() {
        List<String> aStatus = FilterDataManager.INSTANCE.getAStatus();
        Intrinsics.checkNotNullExpressionValue(aStatus, "aStatus");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(aStatus, 0);
        List<String> aCity = FilterDataManager.INSTANCE.getACity();
        Intrinsics.checkNotNullExpressionValue(aCity, "aCity");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(aCity, 0);
        List<String> aSorts = FilterDataManager.INSTANCE.getASorts();
        Intrinsics.checkNotNullExpressionValue(aSorts, "aSorts");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).setData(aSorts, 0);
    }

    private final void initRData() {
        ArrayList<Integer> datas = FilterDataManager.INSTANCE.getDatas(1);
        TextView tv_one = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_one);
        Intrinsics.checkNotNullExpressionValue(tv_one, "tv_one");
        tv_one.setText("类型");
        TextView tv_two = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_two);
        Intrinsics.checkNotNullExpressionValue(tv_two, "tv_two");
        tv_two.setText("同城");
        TextView tv_three = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_three);
        Intrinsics.checkNotNullExpressionValue(tv_three, "tv_three");
        tv_three.setText("排序");
        List<String> rStatus = FilterDataManager.INSTANCE.getRStatus();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rStatus");
        Integer num = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(num, "selects[0]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(rStatus, num.intValue());
        List<String> rCity = FilterDataManager.INSTANCE.getRCity();
        Intrinsics.checkNotNullExpressionValue(rCity, "rCity");
        Integer num2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(num2, "selects[1]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(rCity, num2.intValue());
        List<String> rSorts = FilterDataManager.INSTANCE.getRSorts();
        Intrinsics.checkNotNullExpressionValue(rSorts, "rSorts");
        Integer num3 = datas.get(2);
        Intrinsics.checkNotNullExpressionValue(num3, "selects[2]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).setData(rSorts, num3.intValue());
        TextView tv_money = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setVisibility(8);
        LinearLayout ll_money = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_money);
        Intrinsics.checkNotNullExpressionValue(ll_money, "ll_money");
        ll_money.setVisibility(8);
    }

    private final void resetRData() {
        List<String> rStatus = FilterDataManager.INSTANCE.getRStatus();
        Intrinsics.checkNotNullExpressionValue(rStatus, "rStatus");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(rStatus, 0);
        List<String> rCity = FilterDataManager.INSTANCE.getRCity();
        Intrinsics.checkNotNullExpressionValue(rCity, "rCity");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(rCity, 0);
        List<String> rSorts = FilterDataManager.INSTANCE.getRSorts();
        Intrinsics.checkNotNullExpressionValue(rSorts, "rSorts");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).setData(rSorts, 0);
    }

    private final void initUData() {
        ArrayList<Integer> datas = FilterDataManager.INSTANCE.getDatas(2);
        TextView tv_one = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_one);
        Intrinsics.checkNotNullExpressionValue(tv_one, "tv_one");
        tv_one.setText("类型");
        TextView tv_two = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_two);
        Intrinsics.checkNotNullExpressionValue(tv_two, "tv_two");
        tv_two.setText("同城");
        List<String> uStatus = FilterDataManager.INSTANCE.getUStatus();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uStatus");
        Integer num = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(num, "selects[0]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(uStatus, num.intValue());
        List<String> uCity = FilterDataManager.INSTANCE.getUCity();
        Intrinsics.checkNotNullExpressionValue(uCity, "uCity");
        Integer num2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(num2, "selects[1]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(uCity, num2.intValue());
        SelectView sv_three = (SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three);
        Intrinsics.checkNotNullExpressionValue(sv_three, "sv_three");
        sv_three.setVisibility(8);
        TextView tv_three = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_three);
        Intrinsics.checkNotNullExpressionValue(tv_three, "tv_three");
        tv_three.setVisibility(8);
        TextView tv_money = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setVisibility(8);
        LinearLayout ll_money = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_money);
        Intrinsics.checkNotNullExpressionValue(ll_money, "ll_money");
        ll_money.setVisibility(8);
    }

    private final void resetUData() {
        List<String> uStatus = FilterDataManager.INSTANCE.getUStatus();
        Intrinsics.checkNotNullExpressionValue(uStatus, "uStatus");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(uStatus, 0);
        List<String> uCity = FilterDataManager.INSTANCE.getUCity();
        Intrinsics.checkNotNullExpressionValue(uCity, "uCity");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(uCity, 0);
    }

    private final void initMData() {
        ArrayList<Integer> datas = FilterDataManager.INSTANCE.getDatas(3);
        TextView tv_one = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_one);
        Intrinsics.checkNotNullExpressionValue(tv_one, "tv_one");
        tv_one.setText("类型");
        TextView tv_two = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_two);
        Intrinsics.checkNotNullExpressionValue(tv_two, "tv_two");
        tv_two.setText("排序");
        List<String> mStatus = FilterDataManager.INSTANCE.getMStatus();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mStatus");
        Integer num = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(num, "selects[0]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(mStatus, num.intValue());
        List<String> mCity = FilterDataManager.INSTANCE.getMCity();
        Intrinsics.checkNotNullExpressionValue(mCity, "mCity");
        Integer num2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(num2, "selects[1]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(mCity, num2.intValue());
        SelectView sv_three = (SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three);
        Intrinsics.checkNotNullExpressionValue(sv_three, "sv_three");
        sv_three.setVisibility(8);
        TextView tv_three = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_three);
        Intrinsics.checkNotNullExpressionValue(tv_three, "tv_three");
        tv_three.setVisibility(8);
        TextView tv_money = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setVisibility(8);
        LinearLayout ll_money = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_money);
        Intrinsics.checkNotNullExpressionValue(ll_money, "ll_money");
        ll_money.setVisibility(8);
    }

    private final void resetMData() {
        List<String> mStatus = FilterDataManager.INSTANCE.getMStatus();
        Intrinsics.checkNotNullExpressionValue(mStatus, "mStatus");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(mStatus, 0);
        List<String> mCity = FilterDataManager.INSTANCE.getMCity();
        Intrinsics.checkNotNullExpressionValue(mCity, "mCity");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(mCity, 0);
    }

    private final void initPData() {
        ArrayList<Integer> datas = FilterDataManager.INSTANCE.getDatas(4);
        TextView tv_one = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_one);
        Intrinsics.checkNotNullExpressionValue(tv_one, "tv_one");
        tv_one.setText("状态");
        TextView tv_two = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_two);
        Intrinsics.checkNotNullExpressionValue(tv_two, "tv_two");
        tv_two.setText("排序");
        List<String> pStatus = FilterDataManager.INSTANCE.getPStatus();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pStatus");
        Integer num = datas.get(0);
        Intrinsics.checkNotNullExpressionValue(num, "selects[0]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(pStatus, num.intValue());
        List<String> pSorts = FilterDataManager.INSTANCE.getPSorts();
        Intrinsics.checkNotNullExpressionValue(pSorts, "pSorts");
        Integer num2 = datas.get(1);
        Intrinsics.checkNotNullExpressionValue(num2, "selects[1]");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(pSorts, num2.intValue());
        SelectView sv_three = (SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three);
        Intrinsics.checkNotNullExpressionValue(sv_three, "sv_three");
        sv_three.setVisibility(8);
        TextView tv_three = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_three);
        Intrinsics.checkNotNullExpressionValue(tv_three, "tv_three");
        tv_three.setVisibility(8);
    }

    private final void resetPData() {
        List<String> pStatus = FilterDataManager.INSTANCE.getPStatus();
        Intrinsics.checkNotNullExpressionValue(pStatus, "pStatus");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).setData(pStatus, 0);
        List<String> pSorts = FilterDataManager.INSTANCE.getPSorts();
        Intrinsics.checkNotNullExpressionValue(pSorts, "pSorts");
        ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).setData(pSorts, 0);
    }

    public final void initPListener() {
        ((RoundFrameLayout) _$_findCachedViewById(C4417R.C4422id.rl_sub)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.FilterMovieView$initPListener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int valueMoney;
                valueMoney = FilterMovieView.this.getValueMoney();
                int i = valueMoney - 1;
                if (i >= 0) {
                    FilterMovieView.this.setmMoney(i);
                }
            }
        });
        ((RoundFrameLayout) _$_findCachedViewById(C4417R.C4422id.rl_add)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.FilterMovieView$initPListener$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int valueMoney;
                FilterMovieView filterMovieView = FilterMovieView.this;
                valueMoney = filterMovieView.getValueMoney();
                filterMovieView.setmMoney(valueMoney + 1);
            }
        });
        ((EditText) _$_findCachedViewById(C4417R.C4422id.tv_value)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.FilterMovieView$initPListener$3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                String valueOf = String.valueOf(editable);
                if (valueOf == null || valueOf.length() == 0) {
                    FilterMovieView.this.setmMoney(0);
                    return;
                }
                String valueOf2 = String.valueOf(editable);
                if (valueOf2.length() > 1 && Intrinsics.areEqual(String.valueOf(valueOf2.charAt(0)), "0")) {
                    EditText editText = (EditText) FilterMovieView.this._$_findCachedViewById(C4417R.C4422id.tv_value);
                    int length = valueOf2.length();
                    if (valueOf2 != null) {
                        String substring = valueOf2.substring(1, length);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        editText.setText(substring);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else if (valueOf2.length() > 6) {
                    ((EditText) FilterMovieView.this._$_findCachedViewById(C4417R.C4422id.tv_value)).setText("99999");
                }
                EditText tv_value = (EditText) FilterMovieView.this._$_findCachedViewById(C4417R.C4422id.tv_value);
                Intrinsics.checkNotNullExpressionValue(tv_value, "tv_value");
                ((EditText) FilterMovieView.this._$_findCachedViewById(C4417R.C4422id.tv_value)).setSelection(tv_value.getText().length());
            }
        });
    }

    public final void setmMoney(int i) {
        ((EditText) _$_findCachedViewById(C4417R.C4422id.tv_value)).setText(String.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getValueMoney() {
        EditText tv_value = (EditText) _$_findCachedViewById(C4417R.C4422id.tv_value);
        Intrinsics.checkNotNullExpressionValue(tv_value, "tv_value");
        return Integer.parseInt(tv_value.getText().toString());
    }

    private final void getAData() {
        List<Integer> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).getSelectData())});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getRData() {
        List<Integer> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_three)).getSelectData())});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getUData() {
        List<Integer> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).getSelectData())});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getMData() {
        List<Integer> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).getSelectData()), Integer.valueOf(((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).getSelectData())});
        FilterDataManager.INSTANCE.saveData(this.status, listOf);
        FilterOnClickListener filterOnClickListener = this.filterOnClickListener;
        if (filterOnClickListener != null) {
            filterOnClickListener.onFilterData(listOf);
        }
    }

    private final void getPData() {
        List<Integer> listOf;
        int selectData = ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_one)).getSelectData();
        int selectData2 = ((SelectView) _$_findCachedViewById(C4417R.C4422id.sv_two)).getSelectData();
        EditText tv_value = (EditText) _$_findCachedViewById(C4417R.C4422id.tv_value);
        Intrinsics.checkNotNullExpressionValue(tv_value, "tv_value");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(selectData), Integer.valueOf(selectData2), Integer.valueOf(NumberUtils.getStrintToInt(tv_value.getText().toString()))});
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
