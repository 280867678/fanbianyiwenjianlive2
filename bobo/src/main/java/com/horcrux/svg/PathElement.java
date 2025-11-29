package com.horcrux.svg;

/* access modifiers changed from: package-private */
/* compiled from: PathParser */
public class PathElement {
    Point[] points;
    ElementType type;

    PathElement(ElementType elementType, Point[] pointArr) {
        this.type = elementType;
        this.points = pointArr;
    }
}
