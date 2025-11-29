package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.C5119q;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.k */
/* loaded from: classes3.dex */
public interface AbstractC5031k {
    C5021a arrayNode();

    C5021a arrayNode(int i);

    AbstractC5046v binaryNode(byte[] bArr);

    AbstractC5046v binaryNode(byte[] bArr, int i, int i2);

    AbstractC5046v booleanNode(boolean z);

    AbstractC5046v nullNode();

    AbstractC5046v numberNode(byte b);

    AbstractC5046v numberNode(double d);

    AbstractC5046v numberNode(float f);

    AbstractC5046v numberNode(int i);

    AbstractC5046v numberNode(long j);

    AbstractC5046v numberNode(Byte b);

    AbstractC5046v numberNode(Double d);

    AbstractC5046v numberNode(Float f);

    AbstractC5046v numberNode(Integer num);

    AbstractC5046v numberNode(Long l);

    AbstractC5046v numberNode(Short sh);

    AbstractC5046v numberNode(BigDecimal bigDecimal);

    AbstractC5046v numberNode(BigInteger bigInteger);

    AbstractC5046v numberNode(short s);

    C5040q objectNode();

    AbstractC5046v pojoNode(Object obj);

    AbstractC5046v rawValueNode(C5119q qVar);

    AbstractC5046v textNode(String str);
}
