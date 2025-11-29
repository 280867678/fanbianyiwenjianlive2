package com.seven.movie.dialog.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.dialog.R;
import com.seven.movie.dialog.mvp.adapter.AuditAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020\u0005H\u0014J\b\u0010/\u001a\u00020\u0005H\u0014J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\b\u00101\u001a\u000202H\u0014J\u0006\u00103\u001a\u000202J\u0006\u00104\u001a\u000202J\u0006\u00105\u001a\u000202J\b\u00106\u001a\u000207H\u0002J\u0006\u00108\u001a\u000202J\u0006\u00109\u001a\u000202J\u0006\u0010:\u001a\u000202J\u000e\u0010;\u001a\u0002022\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010<\u001a\u000202R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006="}, d2 = {"Lcom/seven/movie/dialog/view/AuditView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "auditAdapter", "Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;", "getAuditAdapter", "()Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;", "setAuditAdapter", "(Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;)V", "datas", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "listener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "getListener", "()Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setListener", "(Lcom/seven/movie/commonservice/dialog/service/AuditListener;)V", "names", "", "", "getNames", "()[Ljava/lang/String;", "setNames", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "types", "", "getTypes", "()[I", "setTypes", "([I)V", "videoType", "getVideoType", "()I", "setVideoType", "(I)V", "getImplLayoutId", "getMaxWidth", "getSelectData", "init", "", "initData", "initRecyclerView", "initView", "isSelectData", "", "longVideoRecyclerView", "setConfirm", "setLeftMargin", "setRightOnClickListener", "shortVideoRecyclerView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AuditView extends CenterPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private AuditAdapter auditAdapter;
    @NotNull
    private ArrayList<QaCfTypeList> datas;
    @Nullable
    private AuditListener listener;
    @Nullable
    private String[] names;
    @Nullable
    private int[] types;
    private int videoType;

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

    public AuditView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.videoType = 2;
        this.datas = new ArrayList();
    }

    @Nullable
    public final AuditAdapter getAuditAdapter() {
        return this.auditAdapter;
    }

    public final void setAuditAdapter(@Nullable AuditAdapter auditAdapter) {
        this.auditAdapter = auditAdapter;
    }

    @Nullable
    public final String[] getNames() {
        return this.names;
    }

    public final void setNames(@Nullable String[] strArr) {
        this.names = strArr;
    }

    @Nullable
    public final int[] getTypes() {
        return this.types;
    }

    public final void setTypes(@Nullable int[] iArr) {
        this.types = iArr;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    @Nullable
    public final AuditListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable AuditListener auditListener) {
        this.listener = auditListener;
    }

    @NotNull
    public final ArrayList<QaCfTypeList> getDatas() {
        return this.datas;
    }

    public final void setDatas(@NotNull ArrayList<QaCfTypeList> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.datas = arrayList;
    }

    public AuditView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.videoType = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_audit_view;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        Context context = getContext();
        String str = "context";
        Intrinsics.checkNotNullExpressionValue(context, str);
        this.names = context.getResources().getStringArray(R.array.audit_name);
        context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, str);
        this.types = context.getResources().getIntArray(R.array.audit_type);
        ((TextView) _$_findCachedViewById(R.id.tv_confirm)).setOnClickListener(new AuditView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_cancel)).setOnClickListener(new AuditView$initView$2(this));
        setLeftMargin();
        initData();
        initRecyclerView();
    }

    public final void initRecyclerView() {
        int i = this.videoType;
        if (i == 1) {
            longVideoRecyclerView();
        } else if (i == 2) {
            shortVideoRecyclerView();
        }
        this.auditAdapter = new AuditAdapter();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
        recyclerView.setAdapter(this.auditAdapter);
        BaseQuickAdapter baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemClickListener(new AuditView$initRecyclerView$1(this));
        }
        baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(this.datas);
        }
    }

    public final void setConfirm() {
        String str = "tv_confirm";
        if (isSelectData()) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_confirm);
            ((TextView) textView.findViewById(R.id.tv_confirm)).setBackgroundResource(R.drawable.btn_white_nomal);
            TextView textView2 = (TextView) textView.findViewById(R.id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(textView2, str);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            ((TextView) textView.findViewById(R.id.tv_confirm)).setTextColor(ContextCompat.getColor(textView.getContext(), R.color.color_btn_text));
            textView = (TextView) textView.findViewById(R.id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setEnabled(true);
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.tv_confirm)).setBackgroundResource(R.drawable.btn_white_enable_nomal);
        textView = (TextView) _$_findCachedViewById(R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        ((TextView) _$_findCachedViewById(R.id.tv_confirm)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_btn_text));
        textView = (TextView) _$_findCachedViewById(R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setEnabled(false);
    }

    public final void shortVideoRecyclerView() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    public final void longVideoRecyclerView() {
        LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
        recyclerView.setLayoutManager(gridLayoutManager);
    }

    public final void setLeftMargin() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 20.0f);
        Object obj = 1;
        if (this.videoType != 1) {
            obj = null;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_confirm");
        LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (obj != null) {
                dpToPixel *= 2;
            }
            layoutParams2.setMargins(dpToPixel, 0, 0, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    @NotNull
    public final ArrayList<Integer> getSelectData() {
        ArrayList<Integer> arrayList = new ArrayList();
        BaseQuickAdapter baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            Iterable<QaCfTypeList> data = baseQuickAdapter.getData();
            if (data != null) {
                for (QaCfTypeList qaCfTypeList : data) {
                    if (qaCfTypeList.getSelect()) {
                        arrayList.add(Integer.valueOf(qaCfTypeList.getId()));
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean isSelectData() {
        BaseQuickAdapter baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            Iterable<QaCfTypeList> data = baseQuickAdapter.getData();
            if (data != null) {
                for (QaCfTypeList select : data) {
                    if (select.getSelect()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void setRightOnClickListener(@NotNull AuditListener auditListener) {
        Intrinsics.checkNotNullParameter(auditListener, "listener");
        this.listener = auditListener;
    }

    public final void initData() {
        String[] strArr = this.names;
        int length = strArr != null ? strArr.length : 0;
        int i = 0;
        while (i < length) {
            QaCfTypeList qaCfTypeList = new QaCfTypeList();
            String[] strArr2 = this.names;
            qaCfTypeList.setCfName(strArr2 != null ? strArr2[i] : null);
            int[] iArr = this.types;
            qaCfTypeList.setId(iArr != null ? iArr[i] : 0);
            this.datas.add(qaCfTypeList);
            i++;
        }
    }

    protected int getMaxWidth() {
        Object obj = 1;
        if (this.videoType != 1) {
            obj = null;
        }
        return (int) DeviceUtils.dpToPixel(getContext(), obj != null ? 372.0f : 280.0f);
    }
}
