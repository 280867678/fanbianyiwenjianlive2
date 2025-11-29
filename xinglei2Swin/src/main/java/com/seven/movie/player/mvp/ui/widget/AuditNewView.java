package com.seven.movie.player.mvp.ui.widget;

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
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.AuditNewAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tJ\f\u00100\u001a\b\u0012\u0004\u0012\u00020201J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000601J\b\u00104\u001a\u00020\u0006H\u0014J\u0006\u00105\u001a\u000206J\u0006\u00107\u001a\u000206J\u0006\u00108\u001a\u000206J\b\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u000206J\u0012\u0010<\u001a\u0002062\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u0006\u0010?\u001a\u000206J\u0006\u0010@\u001a\u000206J\u000e\u0010A\u001a\u0002062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010B\u001a\u000206R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006C"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/AuditNewView;", "Lcom/seven/movie/player/mvp/ui/widget/BasePlayerDialogView;", "", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "mContext", "(Landroid/content/Context;)V", "auditAdapter", "Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "getAuditAdapter", "()Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "setAuditAdapter", "(Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;)V", "listener", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "getListener", "()Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "setListener", "(Lcom/seven/movie/commonservice/dialog/service/AuditListener;)V", "ll_layout", "Landroid/widget/LinearLayout;", "names", "", "", "getNames", "()[Ljava/lang/String;", "setNames", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "tv_cancel", "Landroid/widget/TextView;", "tv_confirm", "types", "", "getTypes", "()[I", "setTypes", "([I)V", "videoType", "getVideoType", "()I", "setVideoType", "(I)V", "getNewData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getSelectData", "getViewForRes", "initNewView", "", "initRecyclerView", "initWidth", "isSelectData", "", "longVideoRecyclerView", "onClick", "v", "Landroid/view/View;", "setConfirm", "setLeftMargin", "setRightOnClickListener", "shortVideoRecyclerView", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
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

    public void onClick(@Nullable View view) {
    }

    public AuditNewView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        super(context);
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

    public AuditNewView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.videoType = i;
        initNewView();
    }

    protected int getViewForRes() {
        return R.layout.m_new_audit_view;
    }

    public final void initNewView() {
        this.tv_confirm = (TextView) this.contentView.findViewById(R.id.tv_confirm);
        this.tv_cancel = (TextView) this.contentView.findViewById(R.id.tv_cancel);
        this.rv_list = (RecyclerView) this.contentView.findViewById(R.id.rv_list);
        this.ll_layout = (LinearLayout) this.contentView.findViewById(R.id.ll_layout);
        Context context = this.mContext;
        String str = "mContext";
        Intrinsics.checkNotNullExpressionValue(context, str);
        this.names = context.getResources().getStringArray(R.array.audit_name);
        context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, str);
        this.types = context.getResources().getIntArray(R.array.audit_type);
        TextView textView = this.tv_confirm;
        if (textView != null) {
            textView.setOnClickListener(new AuditNewView$initNewView$1(this));
        }
        textView = this.tv_cancel;
        if (textView != null) {
            textView.setOnClickListener(new AuditNewView$initNewView$2(this));
        }
        initWidth();
        setLeftMargin();
        initRecyclerView();
    }

    public final void initWidth() {
        Object obj = 1;
        if (this.videoType != 1) {
            obj = null;
        }
        LayoutParams layoutParams = new LinearLayout.LayoutParams((int) DeviceUtils.dpToPixel(this.mContext, obj != null ? 372.0f : 280.0f), -2);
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
        BaseQuickAdapter baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemClickListener(new AuditNewView$initRecyclerView$1(this));
        }
        baseQuickAdapter = this.auditAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(getNewData());
        }
    }

    public final void setConfirm() {
        TextView textView;
        if (isSelectData()) {
            textView = this.tv_confirm;
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.btn_white_nomal);
            }
            textView = this.tv_confirm;
            if (textView != null) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            textView = this.tv_confirm;
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.color_btn_text));
            }
            textView = this.tv_confirm;
            if (textView != null) {
                textView.setEnabled(true);
                return;
            }
            return;
        }
        textView = this.tv_confirm;
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.btn_white_enable_nomal);
        }
        textView = this.tv_confirm;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textView = this.tv_confirm;
        if (textView != null) {
            textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.color_btn_text));
        }
        textView = this.tv_confirm;
        if (textView != null) {
            textView.setEnabled(false);
        }
    }

    public final void shortVideoRecyclerView() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
    }

    public final void longVideoRecyclerView() {
        LayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 2);
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
    }

    public final void setLeftMargin() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 20.0f);
        Object obj = 1;
        if (this.videoType != 1) {
            obj = null;
        }
        TextView textView = this.tv_confirm;
        LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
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

    @NotNull
    public final ArrayList<QaCfTypeList> getNewData() {
        ArrayList<QaCfTypeList> arrayList = new ArrayList();
        String[] strArr = this.names;
        int length = strArr != null ? strArr.length : 0;
        int i = 0;
        while (i < length) {
            QaCfTypeList qaCfTypeList = new QaCfTypeList();
            String[] strArr2 = this.names;
            qaCfTypeList.setCfName(strArr2 != null ? strArr2[i] : null);
            int[] iArr = this.types;
            qaCfTypeList.setId(iArr != null ? iArr[i] : 0);
            arrayList.add(qaCfTypeList);
            i++;
        }
        return arrayList;
    }
}
