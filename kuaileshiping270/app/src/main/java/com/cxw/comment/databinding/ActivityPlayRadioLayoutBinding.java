package com.cxw.comment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.ext.view.PlayStatusImageView;
import com.cxw.comment.ext.view.SpeedText;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes3.dex */
public final class ActivityPlayRadioLayoutBinding implements ViewBinding {
    @NonNull
    public final ImageView OooO;
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final ImageView OooO0o;
    @NonNull
    public final ImageView OooO0o0;
    @NonNull
    public final ImageView OooO0oO;
    @NonNull
    public final PlayStatusImageView OooO0oo;
    @NonNull
    public final ImageView OooOO0;
    @NonNull
    public final TextView OooOO0O;
    @NonNull
    public final SeekBar OooOO0o;
    @NonNull
    public final CircleImageView OooOOO;
    @NonNull
    public final SpeedText OooOOO0;
    @NonNull
    public final ImageView OooOOOO;

    public ActivityPlayRadioLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull PlayStatusImageView playStatusImageView, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull TextView textView3, @NonNull SeekBar seekBar, @NonNull SpeedText speedText, @NonNull CircleImageView circleImageView, @NonNull ImageView imageView6) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = frameLayout2;
        this.OooO0Oo = textView2;
        this.OooO0o0 = imageView;
        this.OooO0o = imageView2;
        this.OooO0oO = imageView3;
        this.OooO0oo = playStatusImageView;
        this.OooO = imageView4;
        this.OooOO0 = imageView5;
        this.OooOO0O = textView3;
        this.OooOO0o = seekBar;
        this.OooOOO0 = speedText;
        this.OooOOO = circleImageView;
        this.OooOOOO = imageView6;
    }

    @NonNull
    public static ActivityPlayRadioLayoutBinding bind(@NonNull View view) {
        int i = R$id.all_time;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.current_time;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    i = R$id.finish;
                    ImageView imageView = (ImageView) view.findViewById(i);
                    if (imageView != null) {
                        i = R$id.ivLast;
                        ImageView imageView2 = (ImageView) view.findViewById(i);
                        if (imageView2 != null) {
                            i = R$id.ivList;
                            ImageView imageView3 = (ImageView) view.findViewById(i);
                            if (imageView3 != null) {
                                i = R$id.ivMode;
                                PlayStatusImageView playStatusImageView = (PlayStatusImageView) view.findViewById(i);
                                if (playStatusImageView != null) {
                                    i = R$id.ivNext;
                                    ImageView imageView4 = (ImageView) view.findViewById(i);
                                    if (imageView4 != null) {
                                        i = R$id.ivPlay;
                                        ImageView imageView5 = (ImageView) view.findViewById(i);
                                        if (imageView5 != null) {
                                            i = R$id.music_info;
                                            TextView textView3 = (TextView) view.findViewById(i);
                                            if (textView3 != null) {
                                                i = R$id.seekBar;
                                                SeekBar seekBar = (SeekBar) view.findViewById(i);
                                                if (seekBar != null) {
                                                    i = R$id.speed;
                                                    SpeedText speedText = (SpeedText) view.findViewById(i);
                                                    if (speedText != null) {
                                                        i = R$id.thumb;
                                                        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
                                                        if (circleImageView != null) {
                                                            i = R$id.thumb_bg;
                                                            ImageView imageView6 = (ImageView) view.findViewById(i);
                                                            if (imageView6 != null) {
                                                                return new ActivityPlayRadioLayoutBinding((FrameLayout) view, textView, frameLayout, textView2, imageView, imageView2, imageView3, playStatusImageView, imageView4, imageView5, textView3, seekBar, speedText, circleImageView, imageView6);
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
    public static ActivityPlayRadioLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ActivityPlayRadioLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.activity_play_radio_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
