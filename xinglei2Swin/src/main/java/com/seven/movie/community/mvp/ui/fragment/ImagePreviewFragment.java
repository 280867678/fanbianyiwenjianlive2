package com.seven.movie.community.mvp.ui.fragment;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0017J\b\u0010\u0017\u001a\u00020\fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/ImagePreviewFragment;", "Landroidx/fragment/app/Fragment;", "()V", "activity", "Lcom/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity;", "image", "Landroid/widget/ImageView;", "index", "", "getSharedElement", "Landroid/view/View;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImagePreviewFragment extends Fragment {
    public static final ImagePreviewFragment$Companion Companion = new ImagePreviewFragment$Companion(null);
    private HashMap _$_findViewCache;
    private CommunityPreviewActivity activity;
    private ImageView image;
    private int index;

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.activity = (CommunityPreviewActivity) getActivity();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        bundle = getArguments();
        Intrinsics.checkNotNull(bundle);
        this.index = bundle.getInt("index");
    }

    @Nullable
    @TargetApi(21)
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.fragment_large_detail, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…detail, container, false)");
        this.image = (ImageView) layoutInflater.findViewById(R.id.image);
        viewGroup = getArguments();
        Intrinsics.checkNotNull(viewGroup);
        viewGroup = viewGroup.getString("key");
        if (viewGroup == null) {
            viewGroup = "";
        }
        Intrinsics.checkNotNullExpressionValue(viewGroup, "arguments!!.getString(\"key\") ?: \"\"");
        bundle = this.image;
        Intrinsics.checkNotNull(bundle);
        ViewCompat.setTransitionName(bundle, viewGroup);
        viewGroup = this.image;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new ImagePreviewFragment$onCreateView$1(this));
        }
        layoutInflater.getViewTreeObserver().addOnPreDrawListener(new ImagePreviewFragment$onCreateView$2(this));
        return layoutInflater;
    }

    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        String string = arguments.getString("url");
        if (string == null) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "arguments!!.getString(\"url\") ?: \"\"");
        ImageView imageView = this.image;
        if (imageView != null) {
            new HImageConfig(imageView.getContext()).loadImg(imageView, string);
        }
    }

    @Nullable
    public final View getSharedElement() {
        return this.image;
    }
}
