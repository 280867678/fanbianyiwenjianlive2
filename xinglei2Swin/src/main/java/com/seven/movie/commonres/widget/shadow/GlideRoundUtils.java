package com.seven.movie.commonres.widget.shadow;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import android.view.View.OnLayoutChangeListener;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

class GlideRoundUtils {
    GlideRoundUtils() {
    }

    public static void setRoundCorner(final View view, final Drawable drawable, final float f) {
        if (f == 0.0f) {
            if (view.getMeasuredWidth() == null && view.getMeasuredHeight() == null) {
                view.addOnLayoutChangeListener(new OnLayoutChangeListener() {
                    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        ((RequestBuilder) ((RequestBuilder) Glide.with(view).asDrawable().load(drawable).transform(new CenterCrop())).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                            public void onLoadCleared(@Nullable Drawable drawable) {
                            }

                            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                                if (VERSION.SDK_INT <= 16) {
                                    view.setBackgroundDrawable(drawable);
                                } else {
                                    view.setBackground(drawable);
                                }
                            }
                        });
                    }
                });
            } else {
                ((RequestBuilder) ((RequestBuilder) Glide.with(view).asDrawable().load(drawable).transform(new CenterCrop())).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                    public void onLoadCleared(@Nullable Drawable drawable) {
                    }

                    @RequiresApi(api = 16)
                    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                        if (VERSION.SDK_INT <= 16) {
                            view.setBackgroundDrawable(drawable);
                        } else {
                            view.setBackground(drawable);
                        }
                    }
                });
            }
        } else if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
            view.addOnLayoutChangeListener(new OnLayoutChangeListener() {
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view.removeOnLayoutChangeListener(this);
                    ((RequestBuilder) ((RequestBuilder) Glide.with(view).load(drawable).transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int) f)})).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                        public void onLoadCleared(@Nullable Drawable drawable) {
                        }

                        @RequiresApi(api = 16)
                        public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                            if (VERSION.SDK_INT <= 16) {
                                view.setBackgroundDrawable(drawable);
                            } else {
                                view.setBackground(drawable);
                            }
                        }
                    });
                }
            });
        } else {
            ((RequestBuilder) ((RequestBuilder) Glide.with(view).load(drawable).transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int) f)})).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                public void onLoadCleared(@Nullable Drawable drawable) {
                }

                @RequiresApi(api = 16)
                public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                    if (VERSION.SDK_INT <= 16) {
                        view.setBackgroundDrawable(drawable);
                    } else {
                        view.setBackground(drawable);
                    }
                }
            });
        }
    }

    public static void setCorners(final View view, final Drawable drawable, float f, float f2, float f3, float f4) {
        if (f == 0.0f && f2 == 0.0f && f3 == 0.0f && f4 == 0.0f) {
            if (view.getMeasuredWidth() == null && view.getMeasuredHeight() == null) {
                view.addOnLayoutChangeListener(new OnLayoutChangeListener() {
                    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        ((RequestBuilder) Glide.with(view).load(drawable).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                            public void onLoadCleared(@Nullable Drawable drawable) {
                            }

                            @RequiresApi(api = 16)
                            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                                if (VERSION.SDK_INT <= 16) {
                                    view.setBackgroundDrawable(drawable);
                                } else {
                                    view.setBackground(drawable);
                                }
                            }
                        });
                    }
                });
            } else {
                ((RequestBuilder) Glide.with(view).load(drawable).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                    public void onLoadCleared(@Nullable Drawable drawable) {
                    }

                    @RequiresApi(api = 16)
                    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                        if (VERSION.SDK_INT <= 16) {
                            view.setBackgroundDrawable(drawable);
                        } else {
                            view.setBackground(drawable);
                        }
                    }
                });
            }
        } else if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
            final View view2 = view;
            final float f5 = f;
            final float f6 = f2;
            final float f7 = f3;
            final float f8 = f4;
            final Drawable drawable2 = drawable;
            view.addOnLayoutChangeListener(new OnLayoutChangeListener() {
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view2.removeOnLayoutChangeListener(this);
                    ((RequestBuilder) ((RequestBuilder) Glide.with(view2).load(drawable2).transform(new GlideRoundTransform(view2.getContext(), f5, f6, f7, f8))).override(view2.getMeasuredWidth(), view2.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                        public void onLoadCleared(@Nullable Drawable drawable) {
                        }

                        @RequiresApi(api = 16)
                        public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                            if (VERSION.SDK_INT <= 16) {
                                view2.setBackgroundDrawable(drawable);
                            } else {
                                view2.setBackground(drawable);
                            }
                        }
                    });
                }
            });
        } else {
            ((RequestBuilder) ((RequestBuilder) Glide.with(view).load(drawable).transform(new GlideRoundTransform(view.getContext(), f, f2, f3, f4))).override(view.getMeasuredWidth(), view.getMeasuredHeight())).into(new CustomTarget<Drawable>() {
                public void onLoadCleared(@Nullable Drawable drawable) {
                }

                @RequiresApi(api = 16)
                public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                    if (VERSION.SDK_INT <= 16) {
                        view.setBackgroundDrawable(drawable);
                    } else {
                        view.setBackground(drawable);
                    }
                }
            });
        }
    }
}
