package cn.droidlover.xrichtext;

import android.graphics.Bitmap;
import java.io.IOException;

public interface ImageLoader {
    Bitmap getBitmap(String str) throws IOException;
}
