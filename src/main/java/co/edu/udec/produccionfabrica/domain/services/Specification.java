package co.edu.udec.produccionfabrica.domain.services;

public interface Specification<T> {
    boolean isArrived(T t);
}
