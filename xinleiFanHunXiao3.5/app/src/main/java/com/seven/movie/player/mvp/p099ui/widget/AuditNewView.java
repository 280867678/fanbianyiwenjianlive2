package com.seven.movie.player.mvp.p099ui.widget;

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
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.adapter.AuditNewAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tJ\f\u00100\u001a\b\u0012\u0004\u0012\u00020201J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000601J\b\u00104\u001a\u00020\u0006H\u0014J\u0006\u00105\u001a\u000206J\u0006\u00107\u001a\u000206J\u0006\u00108\u001a\u000206J\b\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u000206J\u0012\u0010<\u001a\u0002062\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u0006\u0010?\u001a\u000206J\u0006\u0010@\u001a\u000206J\u000e\u0010A\u001a\u0002062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010B\u001a\u000206R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006C"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/AuditNewView;", "Lcom/seven/movie/player/mvp/ui/widget/BasePlayerDialogView;", "", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "mContext", "(Landroid/content/Context;)V", "auditAdapter", "Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "getAuditAdapter", "()Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "setAuditAdapter", "(Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;)V", "listener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "getListener", "()Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setListener", "(Lcom/seven/movie/commonservice/dialog/service/AuditListener;)V", "ll_layout", "Landroid/widget/LinearLayout;", "names", "", "", "getNames", "()[Ljava/lang/String;", "setNames", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "tv_cancel", "Landroid/widget/TextView;", "tv_confirm", "types", "", "getTypes", "()[I", "setTypes", "([I)V", "videoType", "getVideoType", "()I", "setVideoType", "(I)V", "getNewData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getSelectData", "getViewForRes", "initNewView", "", "initRecyclerView", "initWidth", "isSelectData", "", "longVideoRecyclerView", "onClick", "v", "Landroid/view/View;", "setConfirm", "setLeftMargin", "setRightOnClickListener", "shortVideoRecyclerView", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.AuditNewView */
/* loaded from: classes3.dex */
public final class AuditNewView extends BasePlayerDialogView<Object> {
    @Nullable
    private AuditNewAdapter auditAdapter;
    @Nullable
    private AuditListener listener;
    private LinearLayout ll_layout;
    @Nullable
    private String[] names;
    private RecyclerView rv_list;
    private TextView tv_cancel;
    private TextView tv_confirm;
    @Nullable
    private int[] types;
    private int videoType;

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuditNewView(@NotNull Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.videoType = 2;
    }

    @Nullable
    public final AuditNewAdapter getAuditAdapter() {
        return this.auditAdapter;
    }

    public final void setAuditAdapter(@Nullable AuditNewAdapter auditNewAdapter) {
        this.auditAdapter = auditNewAdapter;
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuditNewView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoType = i;
        initNewView();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return C5255R.C5262layout.m_new_audit_view;
    }

    public final void initNewView() {
        this.tv_confirm = (TextView) this.contentView.findViewById(C5255R.C5260id.tv_confirm);
        this.tv_cancel = (TextView) this.contentView.findViewById(C5255R.C5260id.tv_cancel);
        this.rv_list = (RecyclerView) this.contentView.findViewById(C5255R.C5260id.rv_list);
        this.ll_layout = (LinearLayout) this.contentView.findViewById(C5255R.C5260id.ll_layout);
        Context mContext = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        this.names = mContext.getResources().getStringArray(C5255R.array.audit_name);
        Context mContext2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
        this.types = mContext2.getResources().getIntArray(C5255R.array.audit_type);
        TextView textView = this.tv_confirm;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.AuditNewView$initNewView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AuditListener listener = AuditNewView.this.getListener();
                    if (listener != null) {
                        listener.getAuditData(AuditNewView.this.getSelectData());
                    }
                    AuditListener listener2 = AuditNewView.this.getListener();
                    if (listener2 != null) {
                        listener2.dismiss();
                    }
                }
            });
        }
        TextView textView2 = this.tv_cancel;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.AuditNewView$initNewView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AuditListener listener = AuditNewView.this.getListener();
                    if (listener != null) {
                        listener.dismiss();
                    }
                }
            });
        }
        initWidth();
        setLeftMargin();
        initRecyclerView();
    }

    public final void initWidth() {
        boolean z = true;
        if (this.videoType != 1) {
            z = false;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DeviceUtils.dpToPixel(this.mContext, z ? 372.0f : 280.0f), -2);
        LinearLayout linearLayout = this.ll_layout;
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    public final void initRecyclerView() {
        int i = this.videoType;
        if (i == 1) {
            longVideoRecyclerView();
        } else if (i == 2) {
            shortVideoRecyclerView();
        }
        this.auditAdapter = new AuditNewAdapter();
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.auditAdapter);
        }
        AuditNewAdapter auditNewAdapter = this.auditAdapter;
        if (auditNewAdapter != null) {
            auditNewAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.AuditNewView$initRecyclerView$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i2) {
                    boolean isSelectData;
                    List<QaCfTypeList> data;
                    QaCfTypeList qaCfTypeList;
                    List<QaCfTypeList> data2;
                    QaCfTypeList qaCfTypeList2;
                    AuditNewAdapter auditAdapter = AuditNewView.this.getAuditAdapter();
                    if (!(auditAdapter == null || (data = auditAdapter.getData()) == null || (qaCfTypeList = data.get(i2)) == null)) {
                        AuditNewAdapter auditAdapter2 = AuditNewView.this.getAuditAdapter();
                        qaCfTypeList.setSelect(!((auditAdapter2 == null || (data2 = auditAdapter2.getData()) == null || (qaCfTypeList2 = data2.get(i2)) == null) ? false : qaCfTypeList2.getSelect()));
                    }
                    AuditNewAdapter auditAdapter3 = AuditNewView.this.getAuditAdapter();
                    if (auditAdapter3 != null) {
                        auditAdapter3.notifyItemChanged(i2);
                    }
                    AuditNewView.this.setConfirm();
                    AuditListener listener = AuditNewView.this.getListener();
                    if (listener != null) {
                        isSelectData = AuditNewView.this.isSelectData();
                        listener.isSelectData(isSelectData);
                    }
                }
            });
        }
        AuditNewAdapter auditNewAdapter2 = this.auditAdapter;
        if (auditNewAdapter2 != null) {
            auditNewAdapter2.setNewData(getNewData());
        }
    }

    public final void setConfirm() {
        if (isSelectData()) {
            TextView textView = this.tv_confirm;
            if (textView != null) {
                textView.setBackgroundResource(C5255R.C5259drawable.btn_white_nomal);
            }
            TextView textView2 = this.tv_confirm;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView3 = this.tv_confirm;
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(this.mContext, C5255R.C5258color.color_btn_text));
            }
            TextView textView4 = this.tv_confirm;
            if (textView4 != null) {
                textView4.setEnabled(true);
                return;
            }
            return;
        }
        TextView textView5 = this.tv_confirm;
        if (textView5 != null) {
            textView5.setBackgroundResource(C5255R.C5259drawable.btn_white_enable_nomal);
        }
        TextView textView6 = this.tv_confirm;
        if (textView6 != null) {
            textView6.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView7 = this.tv_confirm;
        if (textView7 != null) {
            textView7.setTextColor(ContextCompat.getColor(this.mContext, C5255R.C5258color.color_btn_text));
        }
        TextView textView8 = this.tv_confirm;
        if (textView8 != null) {
            textView8.setEnabled(false);
        }
    }

    public final void shortVideoRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
    }

    public final void longVideoRecyclerView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 2);
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
    }

    public final void setLeftMargin() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 20.0f);
        boolean z = true;
        if (this.videoType != 1) {
            z = false;
        }
        TextView textView = this.tv_confirm;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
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
        AuditNewAdapter auditNewAdapter = this.auditAdapter;
        if (!(auditNewAdapter == null || (data = auditNewAdapter.getData()) == null)) {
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
        AuditNewAdapter auditNewAdapter = this.auditAdapter;
        if (auditNewAdapter == null || (data = auditNewAdapter.getData()) == null) {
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

    @NotNull
    public final ArrayList<QaCfTypeList> getNewData() {
        ArrayList<QaCfTypeList> arrayList = new ArrayList<>();
        String[] strArr = this.names;
        int length = strArr != null ? strArr.length : 0;
        for (int i = 0; i < length; i++) {
            QaCfTypeList qaCfTypeList = new QaCfTypeList();
            String[] strArr2 = this.names;
            qaCfTypeList.setCfName(strArr2 != null ? strArr2[i] : null);
            int[] iArr = this.types;
            qaCfTypeList.setId(iArr != null ? iArr[i] : 0);
            arrayList.add(qaCfTypeList);
        }
        return arrayList;
    }
}
