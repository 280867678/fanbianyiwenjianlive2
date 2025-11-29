package p123sj.keyboard.utils.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.regex.Pattern;
import p123sj.keyboard.utils.imageloader.ImageBase;

/* renamed from: sj.keyboard.utils.imageloader.ImageLoader */
public class ImageLoader implements ImageBase {
    private static volatile Pattern NUMBER_PATTERN = Pattern.compile("[0-9]*");
    private static volatile ImageLoader instance;
    protected final Context context;

    /* access modifiers changed from: protected */
    public void displayImageFromContent(String str, ImageView imageView) throws FileNotFoundException {
    }

    /* access modifiers changed from: protected */
    public void displayImageFromNetwork(String str, Object obj) throws IOException {
    }

    /* access modifiers changed from: protected */
    public void displayImageFromOtherSource(String str, ImageView imageView) throws IOException {
    }

    public static ImageLoader getInstance(Context context2) {
        if (instance == null) {
            synchronized (ImageLoader.class) {
                if (instance == null) {
                    instance = new ImageLoader(context2);
                }
            }
        }
        return instance;
    }

    public ImageLoader(Context context2) {
        this.context = context2.getApplicationContext();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: sj.keyboard.utils.imageloader.ImageLoader$1 */
    public static /* synthetic */ class C52491 {
        static final /* synthetic */ int[] $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme = new int[ImageBase.Scheme.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x004b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.FILE.ordinal()] = 1;
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.ASSETS.ordinal()] = 2;
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.DRAWABLE.ordinal()] = 3;
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.HTTP.ordinal()] = 4;
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.HTTPS.ordinal()] = 5;
            $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.CONTENT.ordinal()] = 6;
            try {
                $SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // p123sj.keyboard.utils.imageloader.ImageBase
    public void displayImage(String str, ImageView imageView) throws IOException {
        switch (C52491.$SwitchMap$sj$keyboard$utils$imageloader$ImageBase$Scheme[ImageBase.Scheme.ofUri(str).ordinal()]) {
            case 1:
                displayImageFromFile(str, imageView);
                return;
            case 2:
                displayImageFromAssets(str, imageView);
                return;
            case 3:
                displayImageFromDrawable(str, imageView);
                return;
            case 4:
            case 5:
                displayImageFromNetwork(str, imageView);
                return;
            case 6:
                displayImageFromContent(str, imageView);
                return;
            default:
                if (NUMBER_PATTERN.matcher(str).matches()) {
                    displayImageFromResource(Integer.parseInt(str), imageView);
                    return;
                } else {
                    displayImageFromOtherSource(str, imageView);
                    return;
                }
        }
    }

    /* access modifiers changed from: protected */
    public void displayImageFromFile(String str, ImageView imageView) throws IOException {
        String crop = ImageBase.Scheme.FILE.crop(str);
        if (new File(crop).exists()) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(crop);
                if (imageView != null) {
                    imageView.setImageBitmap(decodeFile);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void displayImageFromAssets(String str, ImageView imageView) throws IOException {
        try {
            Bitmap decodeStream = BitmapFactory.decodeStream(this.context.getAssets().open(ImageBase.Scheme.ASSETS.crop(str)));
            if (imageView != null) {
                imageView.setImageBitmap(decodeStream);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public void displayImageFromDrawable(String str, ImageView imageView) {
        String crop = ImageBase.Scheme.DRAWABLE.crop(str);
        int identifier = this.context.getResources().getIdentifier(crop, "mipmap", this.context.getPackageName());
        if (identifier <= 0) {
            identifier = this.context.getResources().getIdentifier(crop, "drawable", this.context.getPackageName());
        }
        if (identifier > 0 && imageView != null) {
            imageView.setImageResource(identifier);
        }
    }

    /* access modifiers changed from: protected */
    public void displayImageFromResource(int i, ImageView imageView) {
        if (i > 0 && imageView != null) {
            imageView.setImageResource(i);
        }
    }
}
