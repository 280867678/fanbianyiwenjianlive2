package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.widget.C1065j;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.dialog.C4417R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0005H\u0014J\b\u0010&\u001a\u00020$H\u0014J\b\u0010'\u001a\u00020$H\u0002J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001c¨\u0006,"}, m104d2 = {"Lcom/seven/movie/dialog/view/SharePostView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "videoType", "", "moveId", "title", "", "(Landroid/content/Context;IILjava/lang/String;)V", "(Landroid/content/Context;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "ll_line", "Landroid/widget/LinearLayout;", "getLl_line", "()Landroid/widget/LinearLayout;", "setLl_line", "(Landroid/widget/LinearLayout;)V", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "getMoveId", "()I", "setMoveId", "(I)V", "getTitle", "()Ljava/lang/String;", C1065j.f695d, "(Ljava/lang/String;)V", "getVideoType", "setVideoType", "dismiss", "", "getImplLayoutId", "init", "initDialog", "initView", "quickShareSave", "showPostView", "showShareView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SharePostView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private final Lazy communityModelService$delegate;
    @Nullable
    private LinearLayout ll_line;
    private LoadingDialog loadingNetDialog;
    private int moveId;
    @Nullable
    private String title;
    private int videoType;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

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
    public SharePostView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = "";
        lazy = LazyKt__LazyJVMKt.lazy(SharePostView$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final int getMoveId() {
        return this.moveId;
    }

    public final void setMoveId(int i) {
        this.moveId = i;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @Nullable
    public final LinearLayout getLl_line() {
        return this.ll_line;
    }

    public final void setLl_line(@Nullable LinearLayout linearLayout) {
        this.ll_line = linearLayout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharePostView(@NotNull Context context, int i, int i2, @Nullable String str) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoType = i;
        this.moveId = i2;
        this.title = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_share_post;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.ll_line = (LinearLayout) findViewById(C4417R.C4422id.ll_line);
        if (!TextUtils.isEmpty(this.title)) {
            showShareView();
        } else {
            showPostView();
        }
        initView();
        initDialog();
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    public final void initView() {
        ((EditText) _$_findCachedViewById(C4417R.C4422id.et_input)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.SharePostView$initView$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    TextView tv_num = (TextView) SharePostView.this._$_findCachedViewById(C4417R.C4422id.tv_num);
                    Intrinsics.checkNotNullExpressionValue(tv_num, "tv_num");
                    tv_num.setText((char) 65288 + editable.length() + "/1000字）");
                }
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.SharePostView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SharePostView.this.dismiss();
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.SharePostView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SharePostView.this.quickShareSave();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        Transformer.getInstance().unDispose();
        super.dismiss();
    }

    public final void showShareView() {
        LinearLayout ll_num = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_num);
        Intrinsics.checkNotNullExpressionValue(ll_num, "ll_num");
        ViewGroup.LayoutParams layoutParams = ll_num.getLayoutParams();
        if (layoutParams != null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 16.0f);
            ((LinearLayout.LayoutParams) layoutParams).setMargins(dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
            TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
            Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
            String str = this.title;
            if (str == null) {
                str = "";
            }
            tv_title.setText(str);
            TextView tv_title2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
            Intrinsics.checkNotNullExpressionValue(tv_title2, "tv_title");
            tv_title2.setGravity(3);
            RoundTextView tv_confirm = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(tv_confirm, "tv_confirm");
            tv_confirm.setText("发布");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public final void showPostView() {
        TextView tv_share_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_share_title);
        Intrinsics.checkNotNullExpressionValue(tv_share_title, "tv_share_title");
        tv_share_title.setVisibility(8);
        LinearLayout linearLayout = this.ll_line;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout ll_num = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_num);
        Intrinsics.checkNotNullExpressionValue(ll_num, "ll_num");
        ViewGroup.LayoutParams layoutParams = ll_num.getLayoutParams();
        if (layoutParams != null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 16.0f);
            ((LinearLayout.LayoutParams) layoutParams).setMargins(dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 24.0f), dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
            TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
            Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
            tv_title.setText("发帖推荐");
            TextView tv_title2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
            Intrinsics.checkNotNullExpressionValue(tv_title2, "tv_title");
            tv_title2.setGravity(17);
            RoundTextView tv_confirm = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(tv_confirm, "tv_confirm");
            tv_confirm.setText("确认");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public final void quickShareSave() {
        EditText et_input = (EditText) _$_findCachedViewById(C4417R.C4422id.et_input);
        Intrinsics.checkNotNullExpressionValue(et_input, "et_input");
        String obj = et_input.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.showShort("分享内容不能为空");
            return;
        }
        PostContent postContent = new PostContent();
        postContent.setPostsContent(obj);
        postContent.setVodId(Integer.valueOf(this.moveId));
        if (this.videoType == 1) {
            postContent.setVodType(2);
        } else {
            postContent.setVodType(1);
        }
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
        communityModelService.quickShareSave(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.dialog.view.SharePostView$quickShareSave$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable Integer num) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = SharePostView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
                ToastUtils.showShort("分享成功");
                SharePostView.this.dismiss();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = SharePostView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }
        }, postContent);
    }
}
