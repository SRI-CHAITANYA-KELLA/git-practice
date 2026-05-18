package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.entity.UserInformation;

@Repository
public interface UserRepository extends JpaRepository<UserInformation, Integer>{
	//userdefined updation method
	List<UserInformation> findByUsername(String name);
	//userdefined updation method
	// we are removed list because email is unique and we can use save()
	UserInformation findByUseremail(String email);
	
}
/*
1. CRUD Operations

| Method                                      | Description                         |
| ------------------------------------------- | ----------------------------------- |
| `save(S entity)`                            | Saves or updates an entity          |
| `saveAll(Iterable<S> entities)`             | Saves or updates multiple entities  |
| `findById(ID id)`                           | Retrieves an entity by its ID       |
| `findAll()`                                 | Retrieves all entities              |
| `findAllById(Iterable<ID> ids)`             | Retrieves all entities by given IDs |
| `existsById(ID id)`                         | Checks if an entity exists by ID    |
| `deleteById(ID id)`                         | Deletes an entity by ID             |
| `delete(T entity)`                          | Deletes a specific entity           |
| `deleteAll(Iterable<? extends T> entities)` | Deletes multiple entities           |
| `deleteAll()`                               | Deletes all records                 |

2. Pagination and Sorting

| Method                          | Description                                   |
| ------------------------------- | --------------------------------------------- |
| `findAll(Sort sort)`            | Returns all entities sorted                   |
| `findAll(Pageable pageable)`    | Returns a page of entities                    |
| `findAllById(Iterable<ID> ids)` | Finds multiple records by IDs with pagination |
| `count()`                       | Returns the total number of entities          |

3. Flush & Batch Operations

| Method                                | Description                                 |
| ------------------------------------- | ------------------------------------------- |
| `flush()`                             | Flushes all pending changes to the database |
| `saveAndFlush(S entity)`              | Saves and flushes immediately               |
| `deleteInBatch(Iterable<T> entities)` | Deletes multiple entities in a batch        |
| `deleteAllInBatch()`                  | Deletes all entities in a batch             |

*/
