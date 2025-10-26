package com.uber.review.sevice.Uber_Review_Service.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="bookingReview")
@Inheritance(strategy = InheritanceType.JOINED)
public class Review extends BaseModel{

    @ Column(nullable = false)
    String content;

    Double rating;

    @Override
    public String toString() {
        {return "Review: "+this.content+" "+this.rating+" "+this.createdAt;}
    }
}
