package com.seven.movie.dialog.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.dialog.C4417R;
import com.seven.movie.dialog.mvp.adapter.AuditAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020\u0005H\u0014J\b\u0010/\u001a\u00020\u0005H\u0014J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\b\u00101\u001a\u000202H\u0014J\u0006\u00103\u001a\u000202J\u0006\u00104\u001a\u000202J\u0006\u00105\u001a\u000202J\b\u00106\u001a\u000207H\u0002J\u0006\u00108\u001a\u000202J\u0006\u00109\u001a\u000202J\u0006\u0010:\u001a\u000202J\u000e\u0010;\u001a\u0002022\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010<\u001a\u000202R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006="}, m104d2 = {"Lcom/seven/movie/dialog/view/AuditView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "auditAdapter", "Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;", "getAuditAdapter", "()Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;", "setAuditAdapter", "(Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;)V", "datas", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "listener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "getListener", "()Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setListener", "(Lcom/seven/movie/commonservice/dialog/service/AuditListener;)V", "names", "", "", "getNames", "()[Ljava/lang/String;", "setNames", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "types", "", "getTypes", "()[I", "setTypes", "([I)V", "videoType", "getVideoType", "()I", "setVideoType", "(I)V", "getImplLayoutId", "getMaxWidth", "getSelectData", "init", "", "initData", "initRecyclerView", "initView", "isSelectData", "", "longVideoRecyclerView", "setConfirm", "setLeftMargin", "setRightOnClickListener", "shortVideoRecyclerView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuditView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoType = 2;
        this.datas = new ArrayList<>();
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuditView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_audit_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.names = context.getResources().getStringArray(C4417R.array.audit_name);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.types = context2.getResources().getIntArray(C4417R.array.audit_type);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.AuditView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuditListener listener = AuditView.this.getListener();
                if (listener != null) {
                    listener.getAuditData(AuditView.this.getSelectData());
                }
                AuditView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.AuditView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuditView.this.dismiss();
            }
        });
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
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4417R.C4422id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setAdapter(this.auditAdapter);
        AuditAdapter auditAdapter = this.auditAdapter;
        if (auditAdapter != null) {
            auditAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.dialog.view.AuditView$initRecyclerView$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i2) {
                    boolean isSelectData;
                    List<QaCfTypeList> data;
                    QaCfTypeList qaCfTypeList;
                    List<QaCfTypeList> data2;
                    QaCfTypeList qaCfTypeList2;
                    AuditAdapter auditAdapter2 = AuditView.this.getAuditAdapter();
                    if (!(auditAdapter2 == null || (data = auditAdapter2.getData()) == null || (qaCfTypeList = data.get(i2)) == null)) {
                        AuditAdapter auditAdapter3 = AuditView.this.getAuditAdapter();
                        qaCfTypeList.setSelect(!((auditAdapter3 == null || (data2 = auditAdapter3.getData()) == null || (qaCfTypeList2 = data2.get(i2)) == null) ? false : qaCfTypeList2.getSelect()));
                    }
                    AuditAdapter auditAdapter4 = AuditView.this.getAuditAdapter();
                    if (auditAdapter4 != null) {
                        auditAdapter4.notifyItemChanged(i2);
                    }
                    AuditView.this.setConfirm();
                    AuditListener listener = AuditView.this.getListener();
                    if (listener != null) {
                        isSelectData = AuditView.this.isSelectData();
                        listener.isSelectData(isSelectData);
                    }
                }
            });
        }
        AuditAdapter auditAdapter2 = this.auditAdapter;
        if (auditAdapter2 != null) {
            auditAdapter2.setNewData(this.datas);
        }
    }

    public final void setConfirm() {
        if (isSelectData()) {
            TextView textView = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
            ((TextView) textView.findViewById(C4417R.C4422id.tv_confirm)).setBackgroundResource(C4417R.C4421drawable.btn_white_nomal);
            TextView tv_confirm = (TextView) textView.findViewById(C4417R.C4422id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(tv_confirm, "tv_confirm");
            tv_confirm.setTypeface(Typeface.DEFAULT_BOLD);
            ((TextView) textView.findViewById(C4417R.C4422id.tv_confirm)).setTextColor(ContextCompat.getColor(textView.getContext(), C4417R.C4420color.color_btn_text));
            TextView tv_confirm2 = (TextView) textView.findViewById(C4417R.C4422id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(tv_confirm2, "tv_confirm");
            tv_confirm2.setEnabled(true);
            return;
        }
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setBackgroundResource(C4417R.C4421drawable.btn_white_enable_nomal);
        TextView tv_confirm3 = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(tv_confirm3, "tv_confirm");
        tv_confirm3.setTypeface(Typeface.DEFAULT_BOLD);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setTextColor(ContextCompat.getColor(getContext(), C4417R.C4420color.color_btn_text));
        TextView tv_confirm4 = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(tv_confirm4, "tv_confirm");
        tv_confirm4.setEnabled(false);
    }

    public final void shortVideoRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4417R.C4422id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(linearLayoutManager);
    }

    public final void longVideoRecyclerView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4417R.C4422id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(gridLayoutManager);
    }

    public final void setLeftMargin() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 20.0f);
        boolean z = true;
        if (this.videoType != 1) {
            z = false;
        }
        TextView tv_confirm = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(tv_confirm, "tv_confirm");
        ViewGroup.LayoutParams layoutParams = tv_confirm.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (z) {
                dpToPixel *= 2;
            }
            layoutParams2.setMargins(dpToPixel, 0, 0, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    @NotNull
    public final ArrayList<Integer> getSelectData() {
        List<QaCfTypeList> data;
        ArrayList<Integer> arrayList = new ArrayList<>();
        AuditAdapter auditAdapter = this.auditAdapter;
        if (!(auditAdapter == null || (data = auditAdapter.getData()) == null)) {
            for (QaCfTypeList qaCfTypeList : data) {
                if (qaCfTypeList.getSelect()) {
                    arrayList.add(Integer.valueOf(qaCfTypeList.getId()));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSelectData() {
        List<QaCfTypeList> data;
        AuditAdapter auditAdapter = this.auditAdapter;
        if (auditAdapter == null || (data = auditAdapter.getData()) == null) {
            return false;
        }
        for (QaCfTypeList qaCfTypeList : data) {
            if (qaCfTypeList.getSelect()) {
                return true;
            }
        }
        return false;
    }

    public final void setRightOnClickListener(@NotNull AuditListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void initData() {
        String[] strArr = this.names;
        int length = strArr != null ? strArr.length : 0;
        for (int i = 0; i < length; i++) {
            QaCfTypeList qaCfTypeList = new QaCfTypeList();
            String[] strArr2 = this.names;
            qaCfTypeList.setCfName(strArr2 != null ? strArr2[i] : null);
            int[] iArr = this.types;
            qaCfTypeList.setId(iArr != null ? iArr[i] : 0);
            this.datas.add(qaCfTypeList);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        boolean z = true;
        if (this.videoType != 1) {
            z = false;
        }
        return (int) DeviceUtils.dpToPixel(getContext(), z ? 372.0f : 280.0f);
    }
}
