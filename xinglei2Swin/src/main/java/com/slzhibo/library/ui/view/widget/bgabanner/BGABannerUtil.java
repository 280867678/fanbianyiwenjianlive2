package com.slzhibo.library.ui.view.widget.bgabanner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;

public class BGABannerUtil {

    private static class LoadBitmapPair<S extends Throwable> extends Pair<Bitmap, S> {
        LoadBitmapPair(@Nullable Bitmap bitmap, @Nullable S s) {
            super(bitmap, s);
        }
    }

    private BGABannerUtil() {
    }

    public static int dp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static int sp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    public static ImageView getItemImageView(Context context, @DrawableRes int i, BGALocalImageSize bGALocalImageSize, ScaleType scaleType) {
        ImageView imageView = new ImageView(context);
        imageView.setImageBitmap(getScaledImageFromResource(context, i, bGALocalImageSize.getMaxWidth(), bGALocalImageSize.getMaxHeight(), bGALocalImageSize.getMinWidth(), bGALocalImageSize.getMinHeight()));
        imageView.setClickable(true);
        imageView.setScaleType(scaleType);
        return imageView;
    }

    public static void resetPageTransformer(List<? extends View> list) {
        if (list != null) {
            for (View view : list) {
                view.setVisibility(0);
                ViewCompat.setAlpha(view, 1.0f);
                ViewCompat.setPivotX(view, ((float) view.getMeasuredWidth()) * 0.5f);
                ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
                ViewCompat.setTranslationX(view, 0.0f);
                ViewCompat.setTranslationY(view, 0.0f);
                ViewCompat.setScaleX(view, 1.0f);
                ViewCompat.setScaleY(view, 1.0f);
                ViewCompat.setRotationX(view, 0.0f);
                ViewCompat.setRotationY(view, 0.0f);
                ViewCompat.setRotation(view, 0.0f);
            }
        }
    }

    public static boolean isIndexNotOutOfBounds(int i, Collection collection) {
        return isCollectionNotEmpty(collection, new Collection[0]) && i < collection.size();
    }

    public static boolean isCollectionEmpty(Collection collection, Collection... collectionArr) {
        if (collection != null) {
            if (collection.isEmpty() == null) {
                collection = collectionArr.length;
                int i = 0;
                while (i < collection) {
                    Collection collection2 = collectionArr[i];
                    if (collection2 != null) {
                        if (!collection2.isEmpty()) {
                            i++;
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static boolean isCollectionNotEmpty(Collection collection, Collection... collectionArr) {
        return isCollectionEmpty(collection, collectionArr) ^ 1;
    }

    @Nullable
    public static Bitmap getScaledImageFromResource(@NonNull Context context, int i, int i2, int i3, float f, float f2) {
        do {
            Pair imageFromResource = getImageFromResource(context, i, i2, i3);
            if (imageFromResource != null && imageFromResource.first != null) {
                break;
            }
            i2 /= 2;
            i3 /= 2;
            if (imageFromResource == null || !(imageFromResource.second instanceof OutOfMemoryError) || ((float) i2) <= f) {
                break;
            }
        } while (((float) i3) > f2);
        if (imageFromResource == null) {
            return null;
        }
        return (Bitmap) imageFromResource.first;
    }

    public static LoadBitmapPair<Throwable> getImageFromResource(@NonNull Context context, int i, int i2, int i3) {
        Options options = new Options();
        Config config = Config.RGB_565;
        if (i2 == 0 && i3 == 0) {
            try {
                options.inPreferredConfig = config;
                context = context.getResources().openRawResource(i);
            } catch (OutOfMemoryError e) {
                i = e;
                context = null;
                i.printStackTrace();
                i2 = new LoadBitmapPair(null, i);
                if (context != null) {
                    return i2;
                }
                context.close();
                return i2;
            } catch (Exception e2) {
                i = e2;
                context = null;
                i.printStackTrace();
                i2 = new LoadBitmapPair(null, i);
                if (context != null) {
                    return i2;
                }
                context.close();
                return i2;
            } catch (Throwable th) {
                i = th;
                context = null;
                if (context != null) {
                    context.close();
                }
                throw i;
            }
            try {
                i = new LoadBitmapPair(BitmapFactory.decodeStream(context, null, options), null);
                context.close();
            } catch (OutOfMemoryError e3) {
                i = e3;
                i.printStackTrace();
                i2 = new LoadBitmapPair(null, i);
                if (context != null) {
                    return i2;
                }
                context.close();
                return i2;
            } catch (Exception e4) {
                i = e4;
                i.printStackTrace();
                i2 = new LoadBitmapPair(null, i);
                if (context != null) {
                    return i2;
                }
                context.close();
                return i2;
            }
        }
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = config;
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            BitmapFactory.decodeStream(openRawResource, null, options);
            openRawResource.reset();
            openRawResource.close();
            int i4 = options.outWidth;
            int i5 = options.outHeight;
            int resizedDimension = getResizedDimension(i2, i3, i4, i5);
            i2 = getResizedDimension(i3, i2, i5, i4);
            options.inJustDecodeBounds = false;
            options.inSampleSize = calculateInSampleSize(options, resizedDimension, i2);
            options.inPreferredConfig = config;
            context = context.getResources().openRawResource(i);
            i = BitmapFactory.decodeStream(context, null, options);
            context.close();
            if (i == 0 || (i.getWidth() <= resizedDimension && i.getHeight() <= i2)) {
                i = new LoadBitmapPair(i, null);
            } else {
                i3 = new LoadBitmapPair(Bitmap.createScaledBitmap(i, resizedDimension, i2, true), null);
                i.recycle();
                i = i3;
            }
        } catch (OutOfMemoryError e5) {
            i = e5;
            context = openRawResource;
            i.printStackTrace();
            i2 = new LoadBitmapPair(null, i);
            if (context != null) {
                return i2;
            }
            context.close();
            return i2;
        } catch (Exception e6) {
            i = e6;
            context = openRawResource;
            try {
                i.printStackTrace();
                i2 = new LoadBitmapPair(null, i);
                if (context != null) {
                    return i2;
                }
                try {
                    context.close();
                    return i2;
                } catch (Context context2) {
                    context2.printStackTrace();
                    return i2;
                }
            } catch (Throwable th2) {
                i = th2;
                if (context2 != null) {
                    try {
                        context2.close();
                    } catch (Context context22) {
                        context22.printStackTrace();
                    }
                }
                throw i;
            }
        } catch (Throwable th3) {
            i = th3;
            context22 = openRawResource;
            if (context22 != null) {
                context22.close();
            }
            throw i;
        }
        if (context22 != null) {
            try {
                context22.close();
            } catch (Context context222) {
                context222.printStackTrace();
            }
        }
        return i;
    }

    public static int getResizedDimension(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        double d;
        if (i == 0) {
            i = (double) i2;
            d = (double) i4;
            Double.isNaN(i);
            Double.isNaN(d);
            i /= d;
            i3 = (double) i3;
            Double.isNaN(i3);
            return (int) (i3 * i);
        } else if (i2 == 0) {
            return i;
        } else {
            d = (double) i4;
            i3 = (double) i3;
            Double.isNaN(d);
            Double.isNaN(i3);
            d /= i3;
            i3 = (double) i;
            Double.isNaN(i3);
            double d2 = (double) i2;
            if (i3 * d > d2) {
                Double.isNaN(d2);
                i = (int) (d2 / d);
            }
            return i;
        }
    }

    public static int calculateInSampleSize(Options options, int i, int i2) {
        int i3 = 1;
        if (i != 0) {
            if (i2 != 0) {
                int i4 = options.outHeight;
                options = options.outWidth;
                if (i4 > i2 || options > i) {
                    i4 /= 2;
                    options /= 2;
                    while (i4 / i3 >= i2 && options / i3 >= i) {
                        i3 *= 2;
                    }
                }
            }
        }
        return i3;
    }
}
