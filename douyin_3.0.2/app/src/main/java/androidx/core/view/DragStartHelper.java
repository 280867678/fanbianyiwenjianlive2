package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: androidx.core.view.e */
/* loaded from: classes.dex */
public class DragStartHelper {

    /* renamed from: a */
    private final View f4029a;

    /* renamed from: b */
    private final AbstractC0501a f4030b;

    /* renamed from: c */
    private int f4031c;

    /* renamed from: d */
    private int f4032d;

    /* renamed from: e */
    private boolean f4033e;

    /* renamed from: f */
    private final View.OnLongClickListener f4034f = new View.OnLongClickListener() { // from class: androidx.core.view.e.1
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return DragStartHelper.this.m34719a(view);
        }
    };

    /* renamed from: g */
    private final View.OnTouchListener f4035g = new View.OnTouchListener() { // from class: androidx.core.view.e.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return DragStartHelper.this.m34718a(view, motionEvent);
        }
    };

    /* compiled from: DragStartHelper.java */
    /* renamed from: androidx.core.view.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0501a {
        /* renamed from: a */
        boolean m34716a(View view, DragStartHelper eVar);
    }

    public DragStartHelper(View view, AbstractC0501a aVar) {
        this.f4029a = view;
        this.f4030b = aVar;
    }

    /* renamed from: a */
    public void m34721a() {
        this.f4029a.setOnLongClickListener(this.f4034f);
        this.f4029a.setOnTouchListener(this.f4035g);
    }

    /* renamed from: b */
    public void m34717b() {
        this.f4029a.setOnLongClickListener(null);
        this.f4029a.setOnTouchListener(null);
    }

    /* renamed from: a */
    public boolean m34718a(View view, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (motionEvent.getAction()) {
            case 0:
                this.f4031c = x;
                this.f4032d = y;
                break;
            case 1:
            case 3:
                this.f4033e = false;
                break;
            case 2:
                if (MotionEventCompat.m34642e(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.f4033e && !(this.f4031c == x && this.f4032d == y)) {
                    this.f4031c = x;
                    this.f4032d = y;
                    this.f4033e = this.f4030b.m34716a(view, this);
                    return this.f4033e;
                }
                break;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m34719a(View view) {
        return this.f4030b.m34716a(view, this);
    }

    /* renamed from: a */
    public void m34720a(Point point) {
        point.set(this.f4031c, this.f4032d);
    }
}
