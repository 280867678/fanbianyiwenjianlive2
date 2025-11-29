package com.cxw.hv_sgp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.tencent.smtt.sdk.WebView;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes5.dex */
public final class SgpActivityArticleBinding implements ViewBinding {
    @NonNull
    public final PlayVideo OooO;
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final FrameLayout OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final CircleImageView OooO0o0;
    @NonNull
    public final NestedScrollView OooO0oO;
    @NonNull
    public final TextView OooO0oo;
    @NonNull
    public final WebView OooOO0;

    public SgpActivityArticleBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView3, @NonNull PlayVideo playVideo, @NonNull WebView webView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = imageView;
        this.OooO0Oo = frameLayout;
        this.OooO0o0 = circleImageView;
        this.OooO0o = textView2;
        this.OooO0oO = nestedScrollView;
        this.OooO0oo = textView3;
        this.OooO = playVideo;
        this.OooOO0 = webView;
    }

    @NonNull
    public static SgpActivityArticleBinding bind(@NonNull View view) {
        int i = R$id.author_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.back;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.bar;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R$id.f897ci;
                    CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
                    if (circleImageView != null) {
                        i = R$id.des;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R$id.nsv;
                            NestedScrollView nestedScrollView = (NestedScrollView) view.findViewById(i);
                            if (nestedScrollView != null) {
                                i = R$id.title;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    i = R$id.video;
                                    PlayVideo playVideo = (PlayVideo) view.findViewById(i);
                                    if (playVideo != null) {
                                        i = R$id.web;
                                        WebView webView = (WebView) view.findViewById(i);
                                        if (webView != null) {
                                            return new SgpActivityArticleBinding((LinearLayout) view, textView, imageView, frameLayout, circleImageView, textView2, nestedScrollView, textView3, playVideo, webView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SgpActivityArticleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static SgpActivityArticleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.sgp_activity_article, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
