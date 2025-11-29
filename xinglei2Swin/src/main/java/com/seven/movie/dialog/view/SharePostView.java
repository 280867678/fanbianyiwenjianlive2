package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.dialog.R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0005H\u0014J\b\u0010&\u001a\u00020$H\u0014J\b\u0010'\u001a\u00020$H\u0002J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001c¨\u0006,"}, d2 = {"Lcom/seven/movie/dialog/view/SharePostView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "videoType", "", "moveId", "title", "", "(Landroid/content/Context;IILjava/lang/String;)V", "(Landroid/content/Context;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "ll_line", "Landroid/widget/LinearLayout;", "getLl_line", "()Landroid/widget/LinearLayout;", "setLl_line", "(Landroid/widget/LinearLayout;)V", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "getMoveId", "()I", "setMoveId", "(I)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getVideoType", "setVideoType", "dismiss", "", "getImplLayoutId", "init", "initDialog", "initView", "quickShareSave", "showPostView", "showShareView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public SharePostView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.title = "";
        this.communityModelService$delegate = LazyKt.lazy(SharePostView$communityModelService$2.INSTANCE);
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

    public SharePostView(@NotNull Context context, int i, int i2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.videoType = i;
        this.moveId = i2;
        this.title = str;
    }

    protected int getImplLayoutId() {
        return R.layout.m_share_post;
    }

    protected void init() {
        super.init();
        this.ll_line = (LinearLayout) findViewById(R.id.ll_line);
        if (TextUtils.isEmpty(this.title)) {
            showPostView();
        } else {
            showShareView();
        }
        initView();
        initDialog();
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    public final void initView() {
        ((EditText) _$_findCachedViewById(R.id.et_input)).addTextChangedListener(new SharePostView$initView$1(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_cancel)).setOnClickListener(new SharePostView$initView$2(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_confirm)).setOnClickListener(new SharePostView$initView$3(this));
    }

    public void dismiss() {
        Transformer.getInstance().unDispose();
        super.dismiss();
    }

    public final void showShareView() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_num);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_num");
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 16.0f);
            ((LinearLayout.LayoutParams) layoutParams).setMargins(dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            String str = "tv_title";
            Intrinsics.checkNotNullExpressionValue(textView, str);
            CharSequence charSequence = this.title;
            if (charSequence == null) {
                charSequence = "";
            }
            textView.setText(charSequence);
            textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setGravity(3);
            RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(roundTextView, "tv_confirm");
            roundTextView.setText("发布");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public final void showPostView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_share_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_share_title");
        textView.setVisibility(8);
        LinearLayout linearLayout = this.ll_line;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_num);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_num");
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 16.0f);
            ((LinearLayout.LayoutParams) layoutParams).setMargins(dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 24.0f), dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 8.0f));
            textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            String str = "tv_title";
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("发帖推荐");
            textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setGravity(17);
            RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(roundTextView, "tv_confirm");
            roundTextView.setText("确认");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public final void quickShareSave() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.et_input);
        Intrinsics.checkNotNullExpressionValue(editText, "et_input");
        Object obj = editText.getText().toString();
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
        ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
        communityModelService.quickShareSave(composeNoLoading, new SharePostView$quickShareSave$1(this), postContent);
    }
}
