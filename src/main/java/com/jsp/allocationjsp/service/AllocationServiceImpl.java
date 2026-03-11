package com.jsp.allocationjsp.service;

import com.jsp.allocationjsp.entity.AllocationEntity;
import com.jsp.allocationjsp.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.InputStream;
import java.time.ZoneId;
import java.util.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AllocationServiceImpl implements AllocationService{

    @Autowired
    AllocationRepository allocationRepository;
    @Override
    public void processAllocation(List<Map<String, Object>> allocationList) {

        List<AllocationEntity> allocationEntityList = allocationList.stream()
                .flatMap(map -> {

                    Integer frequency = map.get("frequency") != null
                            ? (Integer) map.get("frequency")
                            : 5;

                    LocalDate date = (LocalDate) map.get("grantDate") ;


                    return IntStream.range(0, frequency)
                            .mapToObj(i -> {

                                AllocationEntity entity = new AllocationEntity();
                                entity.setStatus("PENDING");

                                LocalDate newDate = date.plusYears(i + 1);

                                // ✅ Convert LocalDate to Date
                                Date convertedDate = Date.from(
                                        newDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
                                );

                                entity.setPlannedAllocationDate(convertedDate);
                                entity.setAllocationYear(newDate.getYear());
                                entity.setCreateDate(new Date());

                                return entity;
                            });
                })
                .collect(Collectors.toList());

        allocationRepository.saveAll(allocationEntityList);
    }
//    @Override
//    public void processAllocation(List<Map<String, Object>> allocationList) {
//
//        List<AllocationEntity> allocationEntityList = allocationList.stream()
//                .flatMap(map -> {
//
//                    int frequency = map.get("frequency") != null
//                            ? ((Number) map.get("frequency")).intValue()
//                            : 5;
//
//                    LocalDate date = map.get("grantDate") != null
//                            ? LocalDate.parse(map.get("grantDate").toString())
//                            : LocalDate.now();
//
//                    return IntStream.range(0, frequency)
//                            .mapToObj(i -> {
//
//                                AllocationEntity entity = new AllocationEntity();
//                                entity.setStatus("PENDING");
//
//                                LocalDate newDate = date.plusYears(i + 1);
//
//                                // ✅ Convert LocalDate to Date
//                                Date convertedDate = Date.from(
//                                        newDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
//                                );
//
//                                entity.setPlannedAllocationDate(convertedDate);
//                                entity.setAllocationYear(newDate.getYear());
//                                entity.setCreateDate(new Date());
//
//                                return entity;
//                            });
//                })
//                .collect(Collectors.toList());
//
//        allocationRepository.saveAll(allocationEntityList);
//    }
//        @Override
//    public void processAllocation(List<Map<String, Object>> allocationList) {
//
//        List<AllocationEntity> entityList = new ArrayList<>();
//
//        for (Map<String, Object> map : allocationList) {
//
//            int frequency = map.get("frequency") != null
//                    ? ((Number) map.get("frequency")).intValue()
//                    : 5;
//
//            LocalDate date = map.get("grantDate") != null
//                    ? LocalDate.parse(map.get("grantDate").toString())
//                    : LocalDate.now();
//
//            for (int i = 0; i < frequency; i++) {
//
//                AllocationEntity entity = new AllocationEntity();
//                entity.setStatus("PENDING");
//
//                LocalDate newDate = date.plusYears(i + 1);
//
//                Date convertedDate = Date.from(
//                        newDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
//                );
//
//                entity.setPlannedAllocationDate(convertedDate);
//                entity.setAllocationYear(newDate.getYear());
//                entity.setCreateDate(new Date());
//
//                entityList.add(entity);
//            }
//        }
//
//        allocationRepository.saveAll(entityList);
//    }
//@Override
//public void processAllocation(List<Map<String, Object>> allocationList) {
//
//    List<AllocationEntity> allocationEntityList = new ArrayList<>();
//
//    for (Map<String, Object> map : allocationList) {
//
//        // Get frequency (default 5)
//        Integer frequency = map.get("frequency") != null
//                ? (Integer) map.get("frequency")
//                : 5;
//
//        // Get grant date
//        LocalDate date = (LocalDate) map.get("grantDate");
//
//        // Get grant number safely
//        Object grantObj = map.get("grantNumber");
//        Integer grantNumber = 0;
//        if (grantObj instanceof Number) {
//            grantNumber = ((Number) grantObj).intValue();
//        }
//
//        // Calculate allocation per year
//        Integer allocationNum = 0;
//        if (frequency != 0) {
//            allocationNum = grantNumber / frequency;
//        }
//
//        for (int i = 0; i < frequency; i++) {
//
//            AllocationEntity entity = new AllocationEntity();
//            entity.setStatus("PENDING");
//
//            LocalDate newDate = date.plusYears(i + 1);
//
//            Date convertedDate = Date.from(
//                    newDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
//            );
//
//            entity.setPlannedAllocationDate(convertedDate);
//            entity.setAllocationYear(newDate.getYear());
//            entity.setCreateDate(new Date());
//
//            // ✅ Set calculated allocation number
//            entity.setAllocationNumber(allocationNum);
//
//            allocationEntityList.add(entity);
//        }
//    }
//
//    allocationRepository.saveAll(allocationEntityList);
//}
}
