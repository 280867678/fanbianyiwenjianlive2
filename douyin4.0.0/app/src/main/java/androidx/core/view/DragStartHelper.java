package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: androidx.core.view.f */
/* loaded from: classes.dex */
public class DragStartHelper {

    /* renamed from: a */
    private final View f5457a;

    /* renamed from: b */
    private final AbstractC0635a f5458b;

    /* renamed from: c */
    private int f5459c;

    /* renamed from: d */
    private int f5460d;

    /* renamed from: e */
    private boolean f5461e;

    /* renamed from: f */
    private final View.OnLongClickListener f5462f = new View.OnLongClickListener() { // from class: androidx.core.view.f.1
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return DragStartHelper.this.m38423a(view);
        }
    };

    /* renamed from: g */
    private final View.OnTouchListener f5463g = new View.OnTouchListener() { // from class: androidx.core.view.f.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return DragStartHelper.this.m38422a(view, motionEvent);
        }
    };

    /* compiled from: DragStartHelper.java */
    /* renamed from: androidx.core.view.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC0635a {
        /* renamed from: a */
        boolean m38420a(View view, DragStartHelper fVar);
    }

    public DragStartHelper(View view, AbstractC0635a aVar) {
        this.f5457a = view;
        this.f5458b = aVar;
    }

    /* renamed from: a */
    public void m38425a() {
        this.f5457a.setOnLongClickListener(this.f5462f);
        this.f5457a.setOnTouchListener(this.f5463g);
    }

    /* renamed from: b */
    public void m38421b() {
        this.f5457a.setOnLongClickListener(null);
        this.f5457a.setOnTouchListener(null);
    }

    /* renamed from: a */
    public boolean m38422a(View view, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (motionEvent.getAction()) {
            case 0:
                this.f5459c = x;
                this.f5460d = y;
                break;
            case 1:
            case 3:
                this.f5461e = false;
                break;
            case 2:
                if (MotionEventCompat.m38346e(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.f5461e && !(this.f5459c == x && this.f5460d == y)) {
                    this.f5459c = x;
                    this.f5460d = y;
                    this.f5461e = this.f5458b.m38420a(view, this);
                    return this.f5461e;
                }
                break;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m38423a(View view) {
        return this.f5458b.m38420a(view, this);
    }

    /* renamed from: a */
    public void m38424a(Point point) {
        point.set(this.f5459c, this.f5460d);
    }
}
