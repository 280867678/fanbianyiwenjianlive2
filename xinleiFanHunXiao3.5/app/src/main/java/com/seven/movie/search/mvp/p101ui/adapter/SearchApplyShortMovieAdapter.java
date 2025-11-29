package com.seven.movie.search.mvp.p101ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.search.C5441R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl.droidsonroids.gif.GifImageView;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0007\b\u0016¢\u0006\u0002\u0010\u0007B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showType", "", "(I)V", "()V", "resId", "(II)V", "getShowType", "()I", "setShowType", "convert", "", "holder", "item", "Companion", "VideoGridInset", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchApplyShortMovieAdapter */
/* loaded from: classes3.dex */
public final class SearchApplyShortMovieAdapter extends HLWBaseAdapter<LVideoPage, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    public static final int TYPE_THREE = 3;
    public static final int TYPE_TWO = 2;
    private int showType;

    public SearchApplyShortMovieAdapter(int i, int i2) {
        super(i2);
        this.showType = 2;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public SearchApplyShortMovieAdapter(int i) {
        this(i, C5441R.C5448layout.item_s_video);
        this.showType = i;
    }

    public SearchApplyShortMovieAdapter() {
        this(2, C5441R.C5448layout.item_s_video);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter$Companion;", "", "()V", "TYPE_THREE", "", "TYPE_TWO", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchApplyShortMovieAdapter$Companion */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable LVideoPage lVideoPage) {
        String coverAddr;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.convert((SearchApplyShortMovieAdapter) holder, (HLWBaseViewHolder) lVideoPage);
        View view = holder.getView(C5441R.C5446id.img_view);
        Intrinsics.checkNotNull(view);
        GifImageView gifImageView = (GifImageView) view;
        String str = null;
        if (this.showType == 2) {
            holder.setText(C5441R.C5446id.text_title, lVideoPage != null ? lVideoPage.getTitle() : null);
        }
        boolean z = false;
        holder.setGone(C5441R.C5446id.tv_error_info, lVideoPage != null ? lVideoPage.isErrorId() : false);
        View view2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "holder.itemView");
        view2.setEnabled(!(lVideoPage != null ? lVideoPage.isErrorId() : false));
        if (lVideoPage == null || !lVideoPage.isShowPrice()) {
            holder.setText(C5441R.C5446id.tv_price, "");
        } else {
            int i = C5441R.C5446id.tv_price;
            StringBuilder sb = new StringBuilder();
            sb.append("¥ ");
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager.getSessionUser();
            if (sessionUser != null) {
                str = sessionUser.getBuyRealPriceForSVideo(lVideoPage.getPrice());
            }
            sb.append(str);
            holder.setText(i, sb.toString());
        }
        if (!(lVideoPage == null || (coverAddr = lVideoPage.getCoverAddr()) == null)) {
            holder.setImageUrl((ImageView) gifImageView, coverAddr);
        }
        if (lVideoPage != null) {
            holder.setText(C5441R.C5446id.text_like, RankDataHelper.INSTANCE.formatCount(Integer.valueOf(lVideoPage.getLikeCount())));
        }
        int i2 = C5441R.C5446id.rl_av_mask;
        if (lVideoPage != null) {
            z = lVideoPage.isSelect();
        }
        holder.setGone(i2, z);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter$VideoGridInset;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "space", "", "showType", "context", "Landroid/content/Context;", "(IILandroid/content/Context;)V", "height", "getHeight", "()I", "setHeight", "(I)V", "getShowType", "setShowType", "getSpace", "setSpace", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", TransferTable.COLUMN_STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchApplyShortMovieAdapter$VideoGridInset */
    /* loaded from: classes3.dex */
    public static final class VideoGridInset extends RecyclerView.ItemDecoration {
        private int height;
        private int showType;
        private int space;

        public VideoGridInset(int i, int i2, @Nullable Context context) {
            this.space = (int) DeviceUtils.dpToPixel(context, i);
            this.showType = i2;
            int screenWidth = (((int) DeviceUtils.getScreenWidth(context)) - (i * (i2 - 1))) / i2;
            if (i2 == 2) {
                this.height = (screenWidth * 300) / 187;
            } else if (i2 == 3) {
                this.height = (screenWidth * 165) / 124;
            }
        }

        public final int getSpace() {
            return this.space;
        }

        public final void setSpace(int i) {
            this.space = i;
        }

        public final int getShowType() {
            return this.showType;
        }

        public final void setShowType(int i) {
            this.showType = i;
        }

        public final int getHeight() {
            return this.height;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int i = this.showType;
            if (i == 3) {
                if (parent.getChildLayoutPosition(view) % 3 == 0) {
                    outRect.right = (this.space / 3) * 2;
                } else if (parent.getChildLayoutPosition(view) % 3 == 1) {
                    int i2 = this.space;
                    outRect.left = i2 / 3;
                    outRect.right = i2 / 3;
                } else if (parent.getChildLayoutPosition(view) % 3 == 2) {
                    outRect.left = (this.space / 3) * 2;
                }
            } else if (i == 2) {
                if (parent.getChildLayoutPosition(view) % 2 == 0) {
                    outRect.right = this.space / 2;
                } else if (parent.getChildLayoutPosition(view) % 2 == 1) {
                    outRect.left = this.space / 2;
                }
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.height;
            view.setLayoutParams(layoutParams);
        }
    }
}
