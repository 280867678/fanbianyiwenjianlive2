package com.seven.movie.hotfix.pack.axmleditor.decode;

public interface IVisitor {
    void visit(BNSNode bNSNode);

    void visit(BTXTNode bTXTNode);

    void visit(BTagNode bTagNode);
}
