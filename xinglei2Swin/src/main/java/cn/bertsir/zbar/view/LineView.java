package cn.bertsir.zbar.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;
import com.gen.mh.webapp_extensions.R;

public class LineView extends View {
    private Canvas canvas;
    private int line_color;
    private Shader mShader;
    private Paint paint;

    public LineView(Context context) {
        super(context);
        this.line_color = getResources().getColor(R.color.web_sdk_common_color);
    }

    public LineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.line_color = getResources().getColor(R.color.web_sdk_common_color);
        this.paint = new Paint();
        this.canvas = new Canvas();
        this.paint.setStyle(Style.FILL);
        this.paint.setStrokeWidth(10.0f);
        this.paint.setAntiAlias(true);
    }

    public void setLinecolor(int i) {
        this.line_color = i;
        invalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String valueOf = String.valueOf(Integer.toHexString(this.line_color));
        valueOf = valueOf.substring(valueOf.length() - 6, valueOf.length() - 0);
        float measuredWidth = (float) getMeasuredWidth();
        int[] iArr = new int[3];
        StringBuilder stringBuilder = new StringBuilder();
        String str = "#00";
        stringBuilder.append(str);
        stringBuilder.append(valueOf);
        iArr[0] = Color.parseColor(stringBuilder.toString());
        iArr[1] = this.line_color;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(valueOf);
        iArr[2] = Color.parseColor(stringBuilder.toString());
        this.mShader = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, null, TileMode.CLAMP);
        this.paint.setShader(this.mShader);
        canvas.drawLine(0.0f, 0.0f, 1.6843096E7f, 0.0f, this.paint);
    }
}
