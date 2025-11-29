package com.cxw.comment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.ext.view.DYLoadingView;

/* loaded from: classes3.dex */
public final class TikTokLayoutStdBinding implements ViewBinding {
    @NonNull
    public final TextView OooO;
    @NonNull
    public final RelativeLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final ImageView OooO0Oo;
    @NonNull
    public final ProgressBar OooO0o;
    @NonNull
    public final LinearLayout OooO0o0;
    @NonNull
    public final SeekBar OooO0oO;
    @NonNull
    public final TextView OooO0oo;
    @NonNull
    public final DYLoadingView OooOO0;
    @NonNull
    public final ImageView OooOO0O;
    @NonNull
    public final LinearLayout OooOO0o;
    @NonNull
    public final ProgressBar OooOOO;
    @NonNull
    public final RelativeLayout OooOOO0;
    @NonNull
    public final ImageView OooOOOO;
    @NonNull
    public final TextView OooOOOo;
    @NonNull
    public final LinearLayout OooOOo;
    @NonNull
    public final TextView OooOOo0;
    @NonNull
    public final ImageView OooOOoo;
    @NonNull
    public final TextView OooOo;
    @NonNull
    public final FrameLayout OooOo0;
    @NonNull
    public final LinearLayout OooOo00;
    @NonNull
    public final TextView OooOo0O;
    @NonNull
    public final TextView OooOo0o;

    public TikTokLayoutStdBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull SeekBar seekBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull DYLoadingView dYLoadingView, @NonNull ImageView imageView4, @NonNull LinearLayout linearLayout2, @NonNull RelativeLayout relativeLayout2, @NonNull ProgressBar progressBar2, @NonNull ImageView imageView5, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull LinearLayout linearLayout3, @NonNull ImageView imageView6, @NonNull LinearLayout linearLayout4, @NonNull FrameLayout frameLayout, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.OooO00o = relativeLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = imageView2;
        this.OooO0Oo = imageView3;
        this.OooO0o0 = linearLayout;
        this.OooO0o = progressBar;
        this.OooO0oO = seekBar;
        this.OooO0oo = textView;
        this.OooO = textView2;
        this.OooOO0 = dYLoadingView;
        this.OooOO0O = imageView4;
        this.OooOO0o = linearLayout2;
        this.OooOOO0 = relativeLayout2;
        this.OooOOO = progressBar2;
        this.OooOOOO = imageView5;
        this.OooOOOo = textView3;
        this.OooOOo0 = textView4;
        this.OooOOo = linearLayout3;
        this.OooOOoo = imageView6;
        this.OooOo00 = linearLayout4;
        this.OooOo0 = frameLayout;
        this.OooOo0O = textView5;
        this.OooOo0o = textView6;
        this.OooOo = textView7;
    }

    @NonNull
    public static TikTokLayoutStdBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.back_tiny;
            ImageView imageView2 = (ImageView) view.findViewById(i);
            if (imageView2 != null) {
                i = R$id.battery_level;
                ImageView imageView3 = (ImageView) view.findViewById(i);
                if (imageView3 != null) {
                    i = R$id.battery_time_layout;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                    if (linearLayout != null) {
                        i = R$id.bottom_progress;
                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                        if (progressBar != null) {
                            i = R$id.bottom_seek_progress;
                            SeekBar seekBar = (SeekBar) view.findViewById(i);
                            if (seekBar != null) {
                                i = R$id.clarity;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    i = R$id.current;
                                    TextView textView2 = (TextView) view.findViewById(i);
                                    if (textView2 != null) {
                                        i = R$id.dy_loading;
                                        DYLoadingView dYLoadingView = (DYLoadingView) view.findViewById(i);
                                        if (dYLoadingView != null) {
                                            i = R$id.fullscreen;
                                            ImageView imageView4 = (ImageView) view.findViewById(i);
                                            if (imageView4 != null) {
                                                i = R$id.layout_bottom;
                                                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                                                if (linearLayout2 != null) {
                                                    i = R$id.layout_top;
                                                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                                                    if (relativeLayout != null) {
                                                        i = R$id.loading;
                                                        ProgressBar progressBar2 = (ProgressBar) view.findViewById(i);
                                                        if (progressBar2 != null) {
                                                            i = R$id.poster;
                                                            ImageView imageView5 = (ImageView) view.findViewById(i);
                                                            if (imageView5 != null) {
                                                                i = R$id.replay_text;
                                                                TextView textView3 = (TextView) view.findViewById(i);
                                                                if (textView3 != null) {
                                                                    i = R$id.retry_btn;
                                                                    TextView textView4 = (TextView) view.findViewById(i);
                                                                    if (textView4 != null) {
                                                                        i = R$id.retry_layout;
                                                                        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                                                        if (linearLayout3 != null) {
                                                                            i = R$id.start;
                                                                            ImageView imageView6 = (ImageView) view.findViewById(i);
                                                                            if (imageView6 != null) {
                                                                                i = R$id.start_layout;
                                                                                LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                                                                if (linearLayout4 != null) {
                                                                                    i = R$id.surface_container;
                                                                                    FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                                                                                    if (frameLayout != null) {
                                                                                        i = R$id.title;
                                                                                        TextView textView5 = (TextView) view.findViewById(i);
                                                                                        if (textView5 != null) {
                                                                                            i = R$id.total;
                                                                                            TextView textView6 = (TextView) view.findViewById(i);
                                                                                            if (textView6 != null) {
                                                                                                i = R$id.video_current_time;
                                                                                                TextView textView7 = (TextView) view.findViewById(i);
                                                                                                if (textView7 != null) {
                                                                                                    return new TikTokLayoutStdBinding((RelativeLayout) view, imageView, imageView2, imageView3, linearLayout, progressBar, seekBar, textView, textView2, dYLoadingView, imageView4, linearLayout2, relativeLayout, progressBar2, imageView5, textView3, textView4, linearLayout3, imageView6, linearLayout4, frameLayout, textView5, textView6, textView7);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static TikTokLayoutStdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public RelativeLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static TikTokLayoutStdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.tik_tok_layout_std, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
